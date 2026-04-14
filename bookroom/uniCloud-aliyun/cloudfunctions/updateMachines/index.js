'use strict';

exports.main = async (event, context) => {
  const db = uniCloud.database();
  const machinesCollection = db.collection('machines');
  const bookingsCollection = db.collection('bookings');
  const {
    action,
    data
  } = event;

  try {
    switch (action) {
      // 添加预约
      case 'addBooking':
        try {
          await bookingsCollection.add(data);
          await machinesCollection.where({
            id: data.machineId
          }).update({
            bookings: db.command.push(data.bookingTime),
            isFree: false,
          });
          return {
            success: true,
            message: '预约成功'
          };
        } catch (error) {
          return {
            success: false,
            message: '预约失败',
            error
          };
        }

        // 取消预约
      case 'removeBooking':
        try {
          await bookingsCollection.where(data).remove();
          const machineRes = await machinesCollection.where({
            id: data.machineId
          }).get();
          const bookingsCount = machineRes.data[0].bookings.length;

          await machinesCollection.where({
            id: data.machineId
          }).update({
            bookings: db.command.pull(data.bookingTime),
            isFree: bookingsCount === 0, // 判断是否空闲
          });

          return {
            success: true,
            message: '取消预约成功'
          };
        } catch (error) {
          return {
            success: false,
            message: '取消预约失败',
            error
          };
        }

        // 添加机器
      case 'add':
        try {
          const res = await machinesCollection.add(data);
          return {
            success: true,
            message: '机器添加成功',
            data: res
          };
        } catch (error) {
          return {
            success: false,
            message: '机器添加失败',
            error
          };
        }

        // 删除机器
      case 'delete':
        try {
          const res = await machinesCollection.where({
            id: data.id
          }).remove();
          return {
            success: true,
            message: '机器删除成功',
            data: res
          };
        } catch (error) {
          return {
            success: false,
            message: '机器删除失败',
            error
          };
        }

        // 更新机器
      case 'update':
        try {
          await machinesCollection.where({
            id: data.id
          }).update(data);
          return {
            success: true,
            message: '机器更新成功'
          };
        } catch (error) {
          return {
            success: false,
            message: '机器更新失败',
            error
          };
        }

        // 获取机器详情
      case 'getDetail':
        try {
          const res = await machinesCollection.where({
            id: data.id
          }).get();
          if (res.data.length > 0) {
            return {
              success: true,
              data: res.data[0]
            };
          } else {
            return {
              success: false,
              message: '未找到机器'
            };
          }
        } catch (error) {
          return {
            success: false,
            message: '获取机器详情失败',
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
    return {
      success: false,
      message: error.message
    };
  }
};