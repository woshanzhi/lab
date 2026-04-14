import {
  ref,
  onMounted
} from 'vue';
import './main.css';
import './add.css';

export default {
  setup() {
    const machines = ref([]);
    const filteredMachines = ref([]);
    const showAddMachineModal = ref(false);
    const showDeleteModal = ref(false);
    const currentMachineId = ref(null);
    const newMachine = ref({
      id: '',
      os: 'Windows 10',
      isFree: true,
      bookings: [],
      isFaulty: false // 默认没有故障
    });
    const timeSlots = ref(['08:00-10:00', '10:00-12:00', '12:00-14:00', '14:00-16:00', '16:00-18:00', '18:00-20:00']);
    const selectedTimeSlot = ref('');
    const welcomeMessage = ref('');
    const showBookingModal = ref(false);
    const currentMachine = ref({});
    const showEditModal = ref(false);
    // 搜索相关的变量
    const searchQuery = ref('');
    const noResults = ref(false);

    // 获取机器数据
    const fetchMachines = async () => {
      try {
        const res = await uniCloud.callFunction({
          name: 'getpc',
          data: {}
        });
        machines.value = res.result.data;
        filteredMachines.value = machines.value;
      } catch (err) {
        console.error('Error fetching machines:', err);
      }
    };

    // 搜索机器
    const searchMachines = () => {
      if (!searchQuery.value) {
        // 如果搜索框为空，恢复所有机器
        filteredMachines.value = machines.value;
        noResults.value = false;
        return;
      }

      // 使用 `id` 来进行精确匹配
      const foundMachine = machines.value.find(machine => machine.id === searchQuery.value);
      if (foundMachine) {
        // 如果找到机器，显示该机器
        filteredMachines.value = [foundMachine];
        noResults.value = false;
      } else {
        // 如果没有找到机器，清空列表并显示没有结果
        filteredMachines.value = [];
        noResults.value = true;
      }
    };

    // 重置搜索框并刷新机器列表
    const resetSearch = async () => {
      searchQuery.value = '';
      await fetchMachines();
      noResults.value = false;
    };
    const checkMachineStatus = (machine) => {
      if (machine.isFaulty) {
        uni.showToast({
          title: '机器故障，无法预约',
          icon: 'none'
        });
        showBookingModal.value = false; // 阻止打开预约弹窗
      }
    };

    const updateMachine = async () => {
      if (!currentMachine.value.os) {
        uni.showToast({
          title: '请选择操作系统',
          icon: 'none'
        });
        return;
      }

      try {
        const res = await uniCloud.callFunction({
          name: 'updatepc',
          data: {
            action: 'update',
            data: {
              os: currentMachine.value.os,
              isFaulty: !currentMachine.value.isFaulty, // 直接设置故障状态
              id: currentMachine.value.id
            }
          }
        });
        if (res.result.success) {
          const index = machines.value.findIndex(machine => machine.id === currentMachine.value.id);
          if (index !== -1) {
            machines.value[index].os = currentMachine.value.os;
            machines.value[index].isFaulty = currentMachine.value.isFaulty; // 直接应用更新的故障状态
            // 注意：这里我们不再自动设置 isFree 状态
            filteredMachines.value = [...machines.value];
          }
          showEditModal.value = false;
          uni.showToast({
            title: '机器信息修改成功',
            icon: 'success'
          });
        } else {
          uni.showToast({
            title: '机器信息修改失败: ' + res.result.message,
            icon: 'none'
          });
        }
      } catch (err) {
        console.error('Error updating machine:', err);
        uni.showToast({
          title: '机器信息修改失败',
          icon: 'none'
        });
      }
    };

    const searchAvailableMachines = () => {
      if (!selectedTimeSlot.value) {
        uni.showToast({
          title: '请选择时间段',
          icon: 'none'
        });
        return;
      }

      filteredMachines.value = machines.value.filter(machine => {
        const bookings = machine.bookings || [];
        return !bookings.includes(selectedTimeSlot.value);
      });
    };

    const addMachine = async () => {
      if (!newMachine.value.id || !newMachine.value.os) {
        uni.showToast({
          title: '请填写完整信息',
          icon: 'none'
        });
        return;
      }

      const existingMachine = machines.value.find(machine => machine.id === newMachine.value.id);
      if (existingMachine) {
        uni.showToast({
          title: '机器编号已存在',
          icon: 'none'
        });
        return;
      }

      try {
        const res = await uniCloud.callFunction({
          name: 'updatepc',
          data: {
            action: 'add',
            data: newMachine.value
          }
        });
        if (res.result.success) {
          machines.value.push(newMachine.value);
          filteredMachines.value = [...machines.value];
          newMachine.value = {
            id: '',
            os: 'Windows 10',
            isFree: true,
            bookings: [],
            isFaulty: false
          };
          showAddMachineModal.value = false;
          uni.showToast({
            title: '机器添加成功',
            icon: 'success'
          });
          await fetchMachines();
        } else {
          uni.showToast({
            title: '机器编号已存在',
            icon: 'none'
          });
        }
      } catch (err) {
        console.error('Error adding machine:', err);
        uni.showToast({
          title: '机器添加失败',
          icon: 'none'
        });
      }
    };

    const confirmDeleteMachine = async () => {
      if (currentMachineId.value) {
        try {
          const result = await uniCloud.callFunction({
            name: 'updatepc',
            data: {
              action: 'delete',
              data: {
                id: currentMachineId.value
              }
            }
          });
          if (result.result.success) {
            machines.value = machines.value.filter(machine => machine.id !== currentMachineId.value);
            filteredMachines.value = filteredMachines.value.filter(machine => machine.id !== currentMachineId
              .value);
            await fetchMachines();
            uni.showToast({
              title: '机器删除成功',
              icon: 'success'
            });
          } else {
            uni.showToast({
              title: '机器删除失败',
              icon: 'none'
            });
          }
        } catch (err) {
          console.error('Error deleting machine:', err);
          uni.showToast({
            title: '机器删除失败',
            icon: 'none'
          });
        } finally {
          showDeleteModal.value = false;
          currentMachineId.value = null;
        }
      }
    };

    const cancelDelete = () => {
      showDeleteModal.value = false;
      currentMachineId.value = null;
    };

    const onTimeSlotChange = (e) => {
      selectedTimeSlot.value = timeSlots.value[e.detail.value];
    };

    const navigateToDetail = (machineId) => {
      uni.navigateTo({
        url: `/pages/add/add?machineId=${machineId}`
      });
    };

    const logout = () => {
      console.log('Logging out...');
      uni.removeStorageSync('userToken');
      uni.redirectTo({
        url: '/pages/login/login'
      });
    };

    const addBooking = async (time, machine) => {
      if (isBooked(time, machine) || machine.isFaulty) {
        uni.showToast({
          title: machine.isFaulty ? '机器故障，无法预约' : '该时间段已被预约',
          icon: 'none'
        });
        return;
      }

      try {
        const res = await uniCloud.callFunction({
          name: 'updatepc',
          data: {
            action: 'addBooking',
            data: {
              machineId: machine.id,
              bookingTime: time,
              bookings: [...machine.bookings, time]
            }
          }
        });

        if (res.result.success) {
          machine.bookings.push(time);
          machine.isFree = false;
          uni.showToast({
            title: '预约成功',
            icon: 'success'
          });
        } else {
          console.error(res.result.message);
        }
      } catch (err) {
        console.error('Error adding booking:', err);
        uni.showToast({
          title: '预约失败',
          icon: 'none'
        });
      }
    };

    const removeBooking = async (time, machine) => {
      if (!isBooked(time, machine)) {
        uni.showToast({
          title: '该时间段未被预约',
          icon: 'none'
        });
        return;
      }

      try {
        const res = await uniCloud.callFunction({
          name: 'updatepc',
          data: {
            action: 'removeBooking',
            data: {
              machineId: machine.id,
              bookingTime: time,
              bookings: machine.bookings.filter(t => t !== time)
            }
          }
        });

        if (res.result.success) {
          machine.bookings = machine.bookings.filter(t => t !== time);
          machine.isFree = true;
          uni.showToast({
            title: '取消预约成功',
            icon: 'success'
          });
        } else {
          console.error(res.result.message);
        }
      } catch (err) {
        console.error('Error removing booking:', err);
        uni.showToast({
          title: '取消预约失败',
          icon: 'none'
        });
      }
    };

    // 检查预约状态
    const isBooked = (time, machine) => {
      return machine.bookings.includes(time);
    };

    // 加载时获取机器信息
    onMounted(fetchMachines);

    return {
      machines,
      filteredMachines,
      showAddMachineModal,
      showDeleteModal,
      currentMachineId,
      newMachine,
      timeSlots,
      selectedTimeSlot,
      welcomeMessage,
      showBookingModal,
      currentMachine,
      showEditModal,
      searchQuery,
      noResults,
      searchMachines,
      resetSearch,
      checkMachineStatus,
      addMachine,
      confirmDeleteMachine,
      cancelDelete,
      onTimeSlotChange,
      navigateToDetail,
      logout,
      addBooking,
      isBooked,
      removeBooking
    };
  }
};