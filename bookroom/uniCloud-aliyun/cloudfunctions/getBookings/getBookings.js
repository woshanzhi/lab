// getBookings.js
'use strict';

exports.main = async (event, context) => {
  const db = uniCloud.database();
  const bookingsCollection = db.collection('bookings');
  const {
    action,
    data
  } = event;

  try {
    switch (action) {
      // 查询所有预约记录
      case 'getAllBookings':
        try {
          const res = await bookingsCollection.get();
          return {
            success: true,
            data: res.data
          };
        } catch (error) {
          return {
            success: false,
            message: '获取预约记录失败',
            error
          };
        }

      default:
        return {
          success: false,
            message: '未知操作'
        };
    }
  } catch (error) {
    console.error('处理请求失败', error);
    return {
      success: false,
      message: error.message
    };
  }
};