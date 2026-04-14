<template>
  <div class="booking-container">
    <!-- 头部 -->
    <div class="header">
      <h1>{{ machineId }} 电脑</h1>
      <div class="room-status-icons">
        <span class="status-icon available">可预约</span>
        <span class="status-icon booked">已预约</span>
        <span class="status-icon unavailable">不可预约</span>
        <span class="status-icon selected">已选定</span>
      </div>
    </div>

    <!-- 预约表 -->
    <div class="booking-table">
      <table>
        <thead>
          <!-- 日期行 -->
          <tr>
            <th>
              <button @click="viewPreviousWeek" class="nav-button">&lt;&lt;</button>
            </th>
            <th v-for="date in dates" :key="date" class="date-header">
              {{ date }}
            </th>
            <th>
              <button @click="viewNextWeek" class="nav-button">&gt;&gt;</button>
            </th>
          </tr>
        </thead>
        <tbody>
          <!-- 时间段行 -->
          <tr v-for="(row, rowIndex) in rows" :key="rowIndex">
            <td>{{ row.time }}</td>
            <td v-for="(cell, cellIndex) in row.cells" :key="cellIndex" :class="{
                  booked: cell.booked,
                  disabled: cell.disabled,
                  available: !cell.booked && !cell.disabled && !cell.selected,
                  selected: cell.selected
                }" @click="selectSlot(rowIndex, cellIndex)">
              <span v-if="cell.booked">已预约</span>
              <span v-else-if="cell.disabled">不可预约</span>
              <span v-else-if="cell.selected">已选定</span>
              <span v-else></span>
            </td>
          </tr>
        </tbody>
      </table>
    </div>

    <!-- 提交按钮 -->
    <div class="submit-button">
      <button :disabled="!hasSelected || selectedSlots.length > 3" @click="submitBooking">提交预约</button>
    </div>
  </div>
</template>

<script>
  export default {
    data() {
      return {
        machineId: '', // 机器编号
        dates: [],
        rows: [],
        hasSelected: false,
        currentDateOffset: 0,
        selectedSlots: [], // 已选定的时间段
        bookedSlots: [], // 已预约的时间段
      };
    },
    methods: {
      // 选择时间段逻辑
      selectSlot(rowIndex, cellIndex) {
        const cell = this.rows[rowIndex].cells[cellIndex];

        if (cell.disabled || cell.booked) {
          return;
        }

        // 更新数据
        this.$set(this.rows[rowIndex].cells, cellIndex, {
          ...cell,
          selected: !cell.selected,
        });

        const slotIndex = this.selectedSlots.findIndex(slot => slot.rowIndex === rowIndex && slot.cellIndex ===
          cellIndex);

        if (slotIndex !== -1) {
          this.selectedSlots.splice(slotIndex, 1);
        } else {
          if (this.selectedSlots.length >= 3) {
            uni.showToast({
              title: '每次最多只能选择3个时间段',
              icon: 'none'
            });
            return;
          }
          this.selectedSlots.push({
            rowIndex,
            cellIndex,
          });
        }

        this.hasSelected = this.selectedSlots.length > 0;
      },

      async addBooking(time) {
        if (this.isBooked(time)) {
          uni.showToast({
            title: '该时间段已被预约',
            icon: 'none'
          });
          return false;
        }

        try {
          const res = await uniCloud.callFunction({
            name: 'updateMachines',
            data: {
              action: 'addBooking',
              data: {
                machineId: this.machineId,
                bookingTime: time,
              },
            },
          });

          if (!res.result.success) {
            console.error(res.result.message);
            return false;
          }
        } catch (err) {
          console.error('Error adding booking:', err);
          return false;
        }

        return true;
      },

      isBooked(time) {
        return this.bookedSlots.some((slot) => slot.time === time);
      },

      async submitBooking() {
        if (!this.hasSelected) {
          uni.showToast({
            title: '请先选定一个时间段再提交。',
            icon: 'none'
          });
          return;
        }

        let allBookedSuccessfully = true;

        for (const {
            rowIndex,
            cellIndex
          }
          of this.selectedSlots) {
          const cell = this.rows[rowIndex].cells[cellIndex];
          const success = await this.addBooking(cell.time);
          if (!success) {
            allBookedSuccessfully = false;
          }
          this.$set(this.rows[rowIndex].cells, cellIndex, {
            ...cell,
            booked: true,
            selected: false,
          });
        }

        if (allBookedSuccessfully) {
          uni.showToast({
            title: '预约成功',
            icon: 'success'
          });
        } else {
          uni.showToast({
            title: '部分时间段预约失败',
            icon: 'none'
          });
        }

        this.bookedSlots = [...this.bookedSlots, ...this.selectedSlots];
        this.selectedSlots = [];
        this.hasSelected = false;

        // 构建预约信息并传递回主页面
        const bookings = this.selectedSlots.map(({
          rowIndex,
          cellIndex
        }) => ({
          machineId: this.machineId,
          time: this.rows[rowIndex].time,
          date: this.dates[cellIndex],
        }));

        uni.redirectTo({
          url: `/pages/index/index?bookings=${encodeURIComponent(JSON.stringify(bookings))}`
        });
      },

      // 日期生成
      generateDates() {
        const today = new Date();
        this.dates = [];
        for (let i = 0; i < 7; i++) {
          const date = new Date(today);
          date.setDate(date.getDate() + i + this.currentDateOffset);
          this.dates.push(date.toLocaleDateString().replace(/\//g, '-'));
        }
      },

      // 时间段和状态生成
      generateRows() {
        const now = new Date();
        const startHour = 8;
        const endHour = 20;
        const interval = 2;

        this.rows = [];
        for (let hour = startHour; hour < endHour; hour += interval) {
          const startTime = `${hour.toString().padStart(2, '0')}:00`;
          const endTime = `${(hour + interval).toString().padStart(2, '0')}:00`;
          const time = `${startTime}-${endTime}`;

          const cells = this.dates.map((date) => {
            const dateObj = new Date(date);
            const slotTime = new Date(dateObj.setHours(hour, 0, 0, 0));
            const isDisabled = now > slotTime;
            return {
              time,
              booked: false,
              disabled: isDisabled,
              selected: false,
            };
          });

          this.rows.push({
            time,
            cells,
          });
        }

        // 恢复已预约的时间段
        this.bookedSlots.forEach(({
          rowIndex,
          cellIndex
        }) => {
          this.$set(this.rows[rowIndex].cells, cellIndex, {
            booked: true,
            disabled: false,
            selected: false,
          });
        });
      },

      viewPreviousWeek() {
        this.currentDateOffset -= 7;
        this.generateDates();
        this.generateRows();
      },

      viewNextWeek() {
        this.currentDateOffset += 7;
        this.generateDates();
        this.generateRows();
      },
    },
    created() {
      this.machineId = this.$route.query.machineId || '未知机器';
      this.generateDates();
      this.generateRows();
    },
  };
</script>

<style scoped>
  .booking-container {
    width: 100%;
    margin: 0 auto;
  }

  .header {
    text-align: center;
    margin-bottom: 20px;
  }

  .room-status-icons {
    margin-top: 10px;
    text-align: center;
  }

  .status-icon {
    display: inline-block;
    margin: 0 10px;
    padding: 5px 10px;
    border-radius: 5px;
    font-weight: bold;
    color: white;
  }

  .status-icon.available {
    background-color: green;
  }

  .status-icon.booked {
    background-color: blue;
  }

  .status-icon.unavailable {
    background-color: gray;
  }

  .status-icon.selected {
    background-color: orange;
  }

  .booking-table {
    width: 100%;
    border-collapse: collapse;
  }

  th,
  td {
    border: 1px solid #ddd;
    text-align: center;
    padding: 8px;
  }

  td.booked {
    background-color: blue !important;
    /* 确保样式优先级 */
    color: white;
  }

  td.disabled {
    background-color: gray;
    color: white;
  }

  td.available {
    background-color: white;
  }

  td.selected {
    background-color: orange;
    color: white;
  }

  .nav-button {
    background: none;
    border: none;
    font-size: 1.2em;
    cursor: pointer;
  }

  .submit-button {
    text-align: center;
    margin-top: 20px;
  }

  .submit-button button {
    background-color: blue;
    color: white;
    border: none;
    padding: 8px 10px;
    /* 调整按钮宽度 */
    cursor: pointer;
    font-size: 14px;
    border-radius: 4px;
  }

  .submit-button button:hover {
    background-color: darkblue;
  }

  .submit-button button:disabled {
    background-color: lightgray;
    cursor: not-allowed;
  }
</style>