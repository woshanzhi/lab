// loginCloudFunction.js
'use strict';

exports.main = async (event, context) => {
  const db = uniCloud.database();
  const usersCollection = db.collection('users');

  const {
    username,
    password
  } = event;

  try {
    const user = await usersCollection.where({
      username,
      password
    }).get();

    if (user.data.length > 0) {
      // 登录成功
      return {
        success: true,
        message: '登录成功',
        data: {
          userId: user.data[0]._id
        }
      };
    } else {
      // 用户名或密码错误
      return {
        success: false,
        message: '用户名或密码错误'
      };
    }
  } catch (error) {
    return {
      success: false,
      message: error.message
    };
  }
};