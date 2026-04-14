import {
  ref
} from 'vue';
/*import './login.css';*/

export default {
  setup() {
    const loginInfo = ref({
      username: '',
      password: ''
    });
    const showRegisterModal = ref(false);
    const registerInfo = ref({
      username: '',
      password: '',
      confirmPassword: ''
    });

    const login = async () => {
      try {
        const res = await uniCloud.callFunction({
          name: 'login',
          data: {
            username: loginInfo.value.username,
            password: loginInfo.value.password
          }
        });
        if (res.result.success) {
          uni.showToast({
            title: '登录成功',
            icon: 'success'
          });
          uni.setStorageSync('username', loginInfo.value.username); // 存储用户名到本地存储
          setTimeout(() => {
            uni.redirectTo({
              url: '/pages/index/index'
            });
          }, 1000); // 延迟1.5秒后跳转，以便显示提示信息
        } else {
          uni.showToast({
            title: '登录失败',
            icon: 'none'
          });
        }
      } catch (err) {
        console.error('Error logging in:', err);
        uni.showToast({
          title: '登录失败',
          icon: 'none'
        });
      }
    };

    const register = async () => {
      if (registerInfo.value.password !== registerInfo.value.confirmPassword) {
        uni.showToast({
          title: '两次密码输入不一致',
          icon: 'none'
        });
        return;
      }

      try {
        const res = await uniCloud.callFunction({
          name: 'register',
          data: {
            username: registerInfo.value.username,
            password: registerInfo.value.password,
            confirmPassword: registerInfo.value.confirmPassword
          }
        });
        if (res.result.success) {
          uni.showToast({
            title: '注册成功',
            icon: 'success'
          });
          showRegisterModal.value = false; // 关闭注册弹窗
          uni.setStorageSync('username', registerInfo.value.username); // 存储用户名到本地存储
        } else {
          uni.showToast({
            title: '用户已存在，注册失败',
            icon: 'none'
          });
        }
      } catch (err) {
        console.error('Error registering:', err);
        uni.showToast({
          title: '信息错误，注册失败',
          icon: 'none'
        });
      }
    };

    return {
      loginInfo,
      showRegisterModal,
      registerInfo,
      login,
      register
    };
  }
};