<template>
  <!-- 头部栏 -->
  <header class="header">
    <h1>{{ welcomeMessage }}</h1>
    <!-- 新增搜索栏 -->
    <input v-model="searchQuery" type="text" placeholder="搜索机器编号" class="search-input" @input="searchMachines" />
    <!-- 侧边栏功能移动到头部栏 -->
    <picker mode="selector" :range="timeSlots" @change="onTimeSlotChange">
      <view class="picker">
        当前选择的时间段:{{ selectedTimeSlot }}
      </view>
    </picker>
    <button @click="searchAvailableMachines">筛选</button>
    <button @click="showAddMachineModal = true">新增机器</button>
    <button @click="resetSearch">重置</button>
    <button @click="logout">退出登录</button>
  </header>
  <view class="content">
    <!-- 显示没有找到结果的提示 -->
    <div v-if="noResults" class="no-results-message">
      没有找到匹配的机器
    </div>
    <!-- 主体内容 -->
    <main class="main-content">
      <div class="machine-item" v-for="machine in filteredMachines" :key="machine.id">
        <div class="machine-info">
          <div class="machine-id">机器编号: <span>{{ machine.id }}</span></div>
          <div class="machine-os">操作系统: <span>{{ machine.os }}</span></div>
          <div class="machine-status">
            状态:
            <span :class="{
                'is-faulty': machine.isFaulty,
                'is-free': !machine.isFaulty && machine.isFree,
                'is-occupied': !machine.isFaulty && !machine.isFree
            }">
              {{ machine.isFaulty ? '故障' : (machine.isFree ? '空闲' : '占用') }}
            </span>
          </div>
        </div>
        <div class="machine-actions">
          <button @click="showBookingModal = true; currentMachine = machine; checkMachineStatus(machine)">预约</button>
          <!-- 修改按钮 -->
          <button @click="showEditModal = true; currentMachine = machine">修改</button>
          <button id="del" @click="showDeleteModal = true; currentMachineId = machine.id">删除</button>
        </div>
      </div>
    </main>

    <!-- 新增机器弹窗 -->
    <view class="modal" v-if="showAddMachineModal">
      <view class="modal-content">
        <h2>新增机器</h2>
        <input v-model="newMachine.id" placeholder="机器编号" />
        <select v-model="newMachine.os">
          <option value="Windows 10">Windows 10</option>
          <option value="Windows 11">Windows 11</option>
          <option value="macOS">macOS</option>
          <option value="Linux">Linux</option>
        </select>
        <button @click="addMachine">确认</button>
        <button @click="showAddMachineModal = false">取消</button>
      </view>
    </view>

    <!-- 预约弹窗 -->
    <view class="modal booking-modal" v-if="showBookingModal">
      <view class="booking-modal-content">
        <h2>预约机器</h2>
        <ul class="details-list">
          <li class="flex-row">
            <label>机器编号:</label>
            <span class="detail-value">
              <input v-model="currentMachine.id" readonly />
            </span>
          </li>
          <li class="flex-row">
            <label>操作系统:</label>
            <span class="detail-value">
              <input v-model="currentMachine.os" readonly />
            </span>
          </li>
          <li class="flex-row">
            <label>状态:</label>
            <span class="detail-value">
              <span
                :class="{'is-free': currentMachine.isFree, 'is-occupied': !currentMachine.isFree}">{{ currentMachine.isFree ? '空闲' : '占用' }}</span>
            </span>
          </li>
        </ul>
        <view class="booking-table">
          <table>
            <thead>
              <tr>
                <th>预约时间</th>
                <th>操作</th>
              </tr>
            </thead>
            <tbody>
              <tr v-for="slot in timeSlots" :key="slot">
                <td>{{ slot }}</td>
                <td>
                  <button v-if="isBooked(slot, currentMachine)" @click="removeBooking(slot, currentMachine)">取消</button>
                  <button v-else @click="addBooking(slot, currentMachine)">预约</button>
                </td>
              </tr>
            </tbody>
          </table>
        </view>
        <button @click="showBookingModal = false">关闭</button>
      </view>
    </view>

    <!-- 删除确认弹窗 -->
    <view class="modal delete-modal" v-if="showDeleteModal">
      <view class="delete-modal-overlay">
        <view class="delete-modal-content">
          <h2>确认删除</h2>
          <p>确定要删除该机器吗？</p>
          <button @click="confirmDeleteMachine">确认</button>
          <button @click="cancelDelete">取消</button>
        </view>
      </view>
    </view>

    <!-- 修改机器弹窗 -->
    <view class="modal edit-modal" v-if="showEditModal">
      <view class="edit-modal-content">
        <h2>修改机器</h2>
        <div class="machine-id-display">
          机器编号: <span class="machine-id-text">{{ currentMachine.id }}</span>
        </div>
        <select v-model="currentMachine.os">
          <option value="Windows 10">Windows 10</option>
          <option value="Windows 11">Windows 11</option>
          <option value="macOS">macOS</option>
          <option value="Linux">Linux</option>
        </select>
        <!-- 故障状态选择框 -->
        <h3>故障状态:</h3>
        <select v-model="currentMachine.isFaulty">
          <option value="false">否</option>
          <option value="true">是</option>
        </select>
        <button @click="updateMachine">确认修改</button>
        <button @click="showEditModal = false">取消</button>
      </view>
    </view>
  </view>

</template>

<script src="./main.js"></script>