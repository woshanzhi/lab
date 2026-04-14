<template>
  <view class="login-container">
    <header class="header">
      <h1>机房预约管理系统</h1>
    </header>

    <!-- 用于包裹登录表单的容器 -->
    <view class="form-container">
      <view class="login-form">
        <h2>登录</h2>
        <input v-model="loginInfo.username" placeholder="用户名" />
        <input v-model="loginInfo.password" type="password" placeholder="密码" />
        <div class="buttons">
          <button @click="login">登录</button>
          <button @click="showRegisterModal = true">注册</button>
        </div>
      </view>
    </view>

    <!-- 注册弹窗 -->
    <view class="modal register-modal" v-if="showRegisterModal">
      <view class="register-modal-content">
        <h2>注册</h2>
        <input v-model="registerInfo.username" placeholder="用户名" />
        <input v-model="registerInfo.password" type="password" placeholder="密码" />
        <input v-model="registerInfo.confirmPassword" type="password" placeholder="确认密码" />
        <button @click="register">注册</button>
        <button @click="showRegisterModal = false">取消</button>
      </view>
    </view>
  </view>
</template>

<script src="./login.js"></script>

<style scoped>
  /* 登录容器样式 */
  .login-container {
    display: flex;
    flex-direction: column;
    justify-content: center;
    align-items: center;
    height: 100vh;
    /* 使容器高度占满整个视口高度 */
    background-color: #f9f9f9;
    font-family: Arial, sans-serif;
  }

  /* 公共样式 */
  .header {
    background: linear-gradient(to top right, #b2ebf2, #ffe0b2);
    color: white;
    padding: 15px;
    width: 100%;
    display: flex;
    align-items: center;
    justify-content: space-between;
    /* 用于将 h1 和按钮分别放置在左右两端 */
  }

  .header h1 {
    margin: 0;
    font-size: 32px;
    flex-grow: 1;
    /* 使 h1 占据剩余空间，从而实现水平居中 */
    text-align: center;
    /* 确保 h1 文本居中 */
  }

  /* 登录表单样式 */
  .login-form {
    width: 300px;
    padding: 20px;
    box-shadow: 0 0 10px rgba(0, 0, 0, 0.1);
    border-radius: 8px;
  }

  /* 登录表单标题样式 */
  .login-form h2 {
    color: #333;
    margin: 0 0 20px 0;
    font-size: 30px;
    text-align: center;
    /* 确保标题居中 */
  }

  /* 用于包裹登录表单的容器 */
  .form-container {
    width: 100%;
    display: flex;
    height: 90vh;
    justify-content: center;
    align-items: center;
  }

  /* 输入框和按钮公共样式 */
  input {
    font-size: 20px;
    margin: 10px auto;
    padding: 10px;
    width: 90%;
    /* 调整宽度为100% */
    border: 1px solid #e0e0e0;
    border-radius: 8px;
  }

  /* 按钮样式 */
  button {
    font-size: 20px;
    margin: 10px auto;
    padding: 6px;
    /* 调整宽度为100% */
    border: 1px solid #e0e0e0;
    border-radius: 8px;
    background: linear-gradient(to top right, #b2ebf2, #ffe0b2);
    color: white;
    border: none;
    cursor: pointer;
    transition: background-color 0.2s;
    width: 45%;
    height: 65px;
  }

  button:active {
    background: linear-gradient(to top right, #b2ebf2, #ffe0b2);
  }

  button:hover {
    background: linear-gradient(to top right, #ffe0b2, #b2ebf2);
  }

  /* 按钮组样式 */
  .buttons {
    display: flex;
    justify-content: space-between;
    margin-top: 20px;
  }

  /* 模态框公共样式 */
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

  /* 注册模态框内容样式 */
  .register-modal-content {
    width: 300px;
    padding: 20px;
    background-color: white;
    border-radius: 8px;
    text-align: center;
    /* 使文本居中 */
  }

  /* 注册模态框内的标题样式 */
  .register-modal-content h2 {
    color: #333;
    margin: 0 0 20px 0;
    font-size: 30px;
  }

  /* 按钮组样式，使按钮并行排列 */
  .register-modal-content .buttons {
    display: flex;
    justify-content: space-between;
    width: 90%;
    /* 使按钮组宽度为100% */
  }

  .register-modal-content button {
    font-size: 16px;
    /* 调整字体大小以适应模态框 */
    padding: 10px;
    margin: 5px 0;
    /* 垂直间距 */
    width: 100%;
    /* 宽度设置为100% */
    border: 1px solid #e0e0e0;
    border-radius: 8px;
  }
</style>