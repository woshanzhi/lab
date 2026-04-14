'use strict';

exports.main = async (event, context) => {
  const db = uniCloud.database();
  const machinesCollection = db.collection('pc');
  const {
    action,
    data
  } = event;

  try {
    switch (action) {
      case 'add':
        try {
          const existingMachine = await db.collection('pc').where({
            id: data.id
          }).get();
          if (existingMachine.data.length > 0) {
            return {
              success: false,
              message: '机器编号已存在'
            };
          } else {
            const res = await db.collection('pc').add(data);
            return {
              success: true,
              message: '机器添加成功',
              data: res
            };
          }
        } catch (err) {
          return {
            success: false,
            message: '机器添加失败',
            error: err
          };
        }
      case 'delete':
        try {
          const res = await db.collection('pc').where({
            id: data.id
          }).remove();
          return {
            success: true,
            message: '机器删除成功',
            data: res
          };
        } catch (err) {
          return {
            success: false,
            message: '机器删除失败',
            error: err
          };
        }

      case 'update':
        const updateResult = await machinesCollection.where({
          id: data.id
        }).update(data);
        const updatedMachine = await machinesCollection.doc(data.id).get(); // 获取更新后的机器信息
        return {
          success: true, message: '机器更新成功', data: updatedMachine.data[0]
        };

      case 'addBooking':
        await machinesCollection.where({
          id: data.machineId
        }).update({
          bookings: db.command.push(data.bookingTime),
          isFree: db.command.set(false) // 直接设置为 false
        });
        return {
          success: true, message: '预约成功'
        };

      case 'removeBooking':
        await machinesCollection.where({
          id: data.machineId
        }).update({
          bookings: db.command.pull(data.bookingTime),
          isFree: db.command.set(true) // 直接设置为 true
        });
        return {
          success: true, message: '取消预约成功'
        };

      case 'getDetail':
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
      default:
        return {
          success: false, message: '未知操作'
        };
    }
  } catch (error) {
    return {
      success: false,
      message: error.message
    };
  }
};