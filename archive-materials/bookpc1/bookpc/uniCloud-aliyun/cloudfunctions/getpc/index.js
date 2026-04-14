'use strict';

exports.main = async (event, context) => {
  const db = uniCloud.database();
  const machinesCollection = db.collection('pc');

  try {
    const res = await machinesCollection.get();
    return {
      success: true,
      data: res.data
    };
  } catch (error) {
    return {
      success: false,
      message: error.message
    };
  }
};