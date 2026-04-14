<template>
  <view class="content">
    <!-- 头部栏 -->
    <header class="header">
      <h1>机房预约管理系统</h1>
      <div class="buttons">
        <button @click="showAddMachineModal = true">新增电脑</button>
        <button @click="fetchAndShowBookings">查询</button>
      </div>
    </header>

    <!-- 主体内容 -->
    <main class="main-content">
      <ul class="machine-list">
        <view class="machine-item" v-for="machine in machines" :key="machine.id">
          <ul class="machine-info">
            <li>电脑编号:
              <span v-if="!editMachineId[machine.id]">{{ machine.id }}</span>
              <input v-if="editMachineId[machine.id]" v-model="editMachineValue" placeholder="新编号" />
              <button @click="toggleEditMachineId(machine.id)">
                {{ editMachineId[machine.id] ? '确定' : '修改' }}
              </button>
            </li>
            <li>操作系统:
              <span v-if="!editMachineOs[machine.id]">{{ machine.os }}</span>
              <input v-if="editMachineOs[machine.id]" v-model="editMachineValue" placeholder="新操作系统" />
              <button @click="toggleEditMachineOs(machine.id)">
                {{ editMachineOs[machine.id] ? '确定' : '修改' }}
              </button>
            </li>
            <li>
              状态: <span :class="{ free: machine.isFree, occupied: !machine.isFree }">
                {{ machine.isFree ? '空闲' : '占用' }}
              </span>
            </li>
            <li>
              <a @click.stop="navigateToDetail(machine.id)">预约》</a>
            </li>
            <li>
              <button @click.stop="confirmDeleteMachine(machine.id)">删除</button>
            </li>
          </ul>
        </view>
      </ul>
    </main>

    <!-- 新增机器弹窗 -->
    <view class="modal" v-if="showAddMachineModal">
      <view class="modal-content">
        <h2>新增电脑</h2>
        <input v-model="newMachine.id" placeholder="电脑编号" />
        <input v-model="newMachine.os" placeholder="操作系统" />
        <button @click="addMachine">确认</button>
        <button @click="showAddMachineModal = false">取消</button>
      </view>
    </view>

    <!-- 预约信息弹窗 -->
    <view class="modal" v-if="showBookingModal">
      <view class="modal-content">
        <h2>预约记录</h2>
        <ul class="booking-list">
          <li v-for="(booking, index) in bookings" :key="index">
            电脑编号: {{ booking.machineId }} | 预约时间: {{ booking.time }} | 预约日期: {{ booking.date }}
          </li>
        </ul>
        <button @click="showBookingModal = false">关闭</button>
      </view>
    </view>
  </view>
</template>

<script>
  import {
    ref,
    reactive,
    onMounted
  } from 'vue';

  export default {
    setup() {
      const machines = ref([]);
      const showAddMachineModal = ref(false);
      const newMachine = reactive({
        id: '',
        os: '',
        isFree: true
      });
      const editMachineId = reactive({});
      const editMachineOs = reactive({});
      const editMachineValue = ref('');
      const bookings = ref([]);
      const showBookingModal = ref(false);

      // 获取机器列表
      const fetchMachines = async () => {
        try {
          const res = await uniCloud.callFunction({
            name: 'getMachines'
          });
          machines.value = res.result.data;
        } catch (error) {
          console.error('获取电脑列表失败', error);
        }
      };

      // 重置机器列表
      const resetMachines = () => {
        fetchMachines();
      };

      // 新增机器
      const addMachine = async () => {
        if (!newMachine.id || !newMachine.os) {
          uni.showToast({
            title: '请填写完整信息',
            icon: 'none'
          });
          return;
        }

        // 检查编号是否唯一
        if (machines.value.some((machine) => machine.id === newMachine.id)) {
          uni.showToast({
            title: '电脑编号已存在',
            icon: 'none'
          });
          return;
        }

        try {
          const res = await uniCloud.callFunction({
            name: 'updateMachines',
            data: {
              action: 'add',
              data: {
                ...newMachine
              }
            },
          });
          if (res.result.success) {
            machines.value.push({
              ...newMachine
            });
            uni.showToast({
              title: '电脑添加成功',
              icon: 'success'
            });
            showAddMachineModal.value = false;
            newMachine.id = '';
            newMachine.os = '';
          } else {
            uni.showToast({
              title: '添加失败',
              icon: 'none'
            });
          }
        } catch (error) {
          console.error('添加机器失败', error);
          uni.showToast({
            title: '添加失败',
            icon: 'none'
          });
        }
      };

      // 编辑机器编号
      const toggleEditMachineId = (machineId) => {
        if (editMachineId[machineId]) {
          if (!editMachineValue.value) {
            uni.showToast({
              title: '编号不能为空',
              icon: 'none'
            });
            return;
          }
          if (machines.value.some((machine) => machine.id === editMachineValue.value)) {
            uni.showToast({
              title: '编号已存在',
              icon: 'none'
            });
            return;
          }

          // 提交修改
          const targetMachine = machines.value.find((machine) => machine.id === machineId);
          targetMachine.id = editMachineValue.value;
          uni.showToast({
            title: '修改成功',
            icon: 'success'
          });
          editMachineId[machineId] = false;
        } else {
          editMachineId[machineId] = true;
          editMachineValue.value = machineId; // 设置当前编辑值
        }
      };

      // 编辑机器操作系统
      const toggleEditMachineOs = (machineId) => {
        if (editMachineOs[machineId]) {
          if (!editMachineValue.value) {
            uni.showToast({
              title: '操作系统不能为空',
              icon: 'none'
            });
            return;
          }

          // 提交修改
          const targetMachine = machines.value.find((machine) => machine.id === machineId);
          targetMachine.os = editMachineValue.value;
          uni.showToast({
            title: '修改成功',
            icon: 'success'
          });
          editMachineOs[machineId] = false;
        } else {
          editMachineOs[machineId] = true;
          editMachineValue.value = machines.value.find(machine => machine.id === machineId).os; // 设置当前操作系统值
        }
      };

      // 删除机器
      const confirmDeleteMachine = (machineId) => {
        uni.showModal({
          title: '确认删除',
          content: '确定要删除该电脑吗？',
          success: async (res) => {
            if (res.confirm) {
              try {
                const result = await uniCloud.callFunction({
                  name: 'updateMachines',
                  data: {
                    action: 'delete',
                    data: {
                      id: machineId
                    }
                  },
                });
                if (result.result.success) {
                  machines.value = machines.value.filter((machine) => machine.id !== machineId);
                  uni.showToast({
                    title: '电脑删除成功',
                    icon: 'success'
                  });
                } else {
                  uni.showToast({
                    title: '删除失败',
                    icon: 'none'
                  });
                }
              } catch (error) {
                console.error('删除电脑失败', error);
                uni.showToast({
                  title: '删除失败',
                  icon: 'none'
                });
              }
            }
          },
        });
      };

      const navigateToDetail = (machineId) => {
        uni.navigateTo({
          url: `/pages/machine-detail/machine-detail?machineId=${machineId}`
        });
      };

      // 获取并显示预约信息
      const fetchAndShowBookings = async () => {
        try {
          const res = await uniCloud.callFunction({
            name: 'getBookings', // 直接使用云函数名称
            data: {
              action: 'getAllBookings'
            }
          });
          console.log('获取预约信息成功:', res); // 添加调试信息
          if (res && res.result && Array.isArray(res.result.data)) {
            bookings.value = res.result.data;
            showBookingModal.value = true;
          } else {
            throw new Error('响应数据格式不符合预期');
          }
        } catch (error) {
          console.error('获取预约信息失败', error); // 打印详细的错误信息
          console.error('响应对象:', JSON.stringify(error)); // 打印详细的响应对象
          uni.showToast({
            title: '获取预约信息失败',
            icon: 'none'
          });
        }
      };

      onMounted(() => {
        fetchMachines();
      });

      return {
        machines,
        showAddMachineModal,
        newMachine,
        addMachine,
        resetMachines,
        editMachineId,
        editMachineOs,
        editMachineValue,
        toggleEditMachineId,
        toggleEditMachineOs,
        confirmDeleteMachine,
        navigateToDetail,
        bookings,
        showBookingModal,
        fetchAndShowBookings,
      };
    },
  };
</script>

<style scoped>
  .content {
    padding: 20px;
    background-color: #f9f9f9;
    font-family: Arial, sans-serif;
  }

  .header {
    background-color: #134857;
    color: white;
    padding: 15px;
    text-align: center;
    display: flex;
    justify-content: space-between;
    align-items: center;
  }

  .header h1 {
    margin: 0;
    font-size: 24px;
  }

  .header button {
    padding: 5px 10px;
    background-color: #134857;
    color: white;
    border: none;
    border-radius: 4px;
    cursor: pointer;
    transition: background-color 0.2s;
    margin-left: 10px;
  }

  .header button:hover {
    background-color: #0c343f;
  }

  .main-content {
    max-width: 1200px;
    margin: 0 auto;
  }

  .machine-list {
    list-style-type: none;
    padding: 0;
    margin: 0;
    display: flex;
    flex-wrap: wrap;
    gap: 20px;
  }

  .machine-item {
    background-color: white;
    border: 1px solid #e0e0e0;
    border-radius: 8px;
    box-shadow: 0 4px 8px rgba(0, 0, 0, 0.1);
    padding: 20px;
    width: calc(20% - 20px);
    cursor: pointer;
    transition: transform 0.2s;
  }

  .machine-item:hover {
    transform: translateY(-5px);
  }

  .machine-info {
    list-style-type: none;
    padding: 0;
    margin: 0;
    line-height: 1.5;
  }

  .machine-info li {
    margin-bottom: 10px;
    color: #666;
  }

  .machine-info li span {
    color: #333;
    font-weight: bold;
  }

  .free {
    color: #134857;
  }

  .occupied {
    color: #ff5252;
  }

  .modal {
    position: fixed;
    top: 0;
    left: 0;
    right: 0;
    bottom: 0;
    background-color: rgba(0, 0, 0, 0.5);
    display: flex;
    justify-content: center;
    align-items: center;
  }

  .modal-content {
    background-color: white;
    padding: 20px;
    border-radius: 8px;
    box-shadow: 0 4px 8px rgba(0, 0, 0, 0.1);
    text-align: center;
  }

  .modal-content input {
    margin: 10px 0;
    padding: 5px;
    width: 100%;
  }

  .modal-content label {
    display: block;
    margin: 10px 0;
  }

  .modal-content button {
    padding: 5px 10px;
    background-color: #134857;
    color: white;
    border: none;
    border-radius: 4px;
    cursor: pointer;
    transition: background-color 0.2s;
    margin: 5px;
  }

  .modal-content button:hover {
    background-color: #0c343f;
  }

  .buttons {
    display: flex;
    align-items: center;
  }

  .buttons button {
    margin-left: 10px;
  }

  .machine-more a {
    color: #134857;
    cursor: pointer;
    text-decoration: none;
  }

  .machine-more a:hover {
    text-decoration: underline;
  }

  .machine-delete button {
    color: #a61b29;
    border: none;
    border-radius: 4px;
    cursor: pointer;
    transition: background-color 0.2s;
  }

  .machine-delete button:hover {
    background-color: #eee;
  }
</style>