'use strict';

// initUsers.js
exports.main = async (event, context) => {
  const db = uniCloud.database();
  const usersCollection = db.collection('users');

  // 假设我们有一些初始用户数据
  const initialData = [{
      username: 'user1',
      password: 'password1'
    },
    {
      username: 'user2',
      password: 'password2'
    },
    // ...更多初始用户
  ];

  try {
    // 清空集合中的所有数据
    await usersCollection.remove();

    // 添加初始用户数据
    await usersCollection.add(initialData);

    return {
      success: true,
      message: '用户数据库初始化成功'
    };
  } catch (error) {
    return {
      success: false,
      message: error.message
    };
  }
};