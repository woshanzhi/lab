// registerCloudFunction.js
'use strict';

exports.main = async (event, context) => {
  console.log('Received event:', event); // 添加日志输出
  const db = uniCloud.database();
  const usersCollection = db.collection('users');

  const {
    username,
    password,
    confirmPassword
  } = event;

  if (!username || !password || !confirmPassword) {
    return {
      success: false,
      message: '缺少必要的注册信息'
    };
  }

  if (password !== confirmPassword) {
    return {
      success: false,
      message: '两次输入的密码不一致'
    };
  }

  try {
    const existingUser = await usersCollection.where({
      username
    }).get();

    console.log('Existing user:', existingUser); // 添加日志输出

    if (existingUser.data.length > 0) {
      // 用户名已存在
      return {
        success: false,
        message: '用户名已存在'
      };
    } else {
      // 添加新用户
      const result = await usersCollection.add({
        username,
        password // 注意：实际应用中应该使用加密后的密码
      });

      console.log('New user added:', result); // 添加日志输出

      return {
        success: true,
        message: '注册成功',
        data: {
          userId: result.id
        }
      };
    }
  } catch (error) {
    console.error('Error:', error); // 添加日志输出
    return {
      success: false,
      message: error.message
    };
  }
};