'use strict';
// initMachines.js
exports.main = async (event, context) => {
  const db = uniCloud.database();
  const machinesCollection = db.collection('pc');

  const initialData = Array.from({
    length: 20
  }, (_, i) => ({
    id: String(i + 1).padStart(3, '0'),
    os: 'Windows 10',
    isFree: true,
    bookings: generateRandomBookings(),
    isFaulty: false // 默认没有故障
  }));

  try {
    await machinesCollection.remove();
    await machinesCollection.add(initialData);

    return {
      success: true,
      message: '数据库初始化成功'
    };
  } catch (error) {
    return {
      success: false,
      message: error.message
    };
  }
};

function generateRandomBookings() {
  const timeSlots = ['08:00-10:00', '10:00-12:00', '12:00-14:00', '14:00-16:00', '16:00-18:00', '18:00-20:00'];
  const numBookings = Math.floor(Math.random() * 4);
  const bookings = [];

  for (let i = 0; i < numBookings; i++) {
    const randomIndex = Math.floor(Math.random() * timeSlots.length);
    const bookingTime = timeSlots[randomIndex];
    if (!bookings.includes(bookingTime)) {
      bookings.push(bookingTime);
    }
  }

  return bookings;
}