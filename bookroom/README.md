# 实验室预约系统

一个基于 `uni-app + Vue 3 + uniCloud` 实现的实验室电脑预约课程设计项目。系统支持实验室电脑展示、电脑新增/删除、预约时间段选择、预约记录查询等功能，适合用于课程设计展示与 GitHub 项目归档。

## 项目简介

本项目面向实验室机房管理场景，实现了基础的实验室电脑预约流程：

- 展示实验室电脑列表
- 新增电脑、删除电脑
- 查看电脑状态
- 进入详情页选择预约时间段
- 查询全部预约记录
- 通过 `uniCloud` 云函数读写数据库

## 功能说明

### 1. 首页管理
- 展示电脑编号、操作系统、当前状态
- 支持新增电脑
- 支持删除电脑
- 支持跳转到预约详情页
- 支持查询全部预约记录

### 2. 预约管理
- 以周视图展示可预约时间段
- 支持选择时间段并提交预约
- 单次最多选择 3 个时间段
- 已过期时间段不可预约

### 3. 云端数据管理
- `getMachines`：获取电脑列表
- `updateMachines`：新增电脑、删除电脑、提交预约、取消预约、获取详情
- `getBookings`：查询预约记录
- `initMachines`：初始化测试数据

## 项目结构

```text
bookroom/
├─ pages/                             页面文件
│  ├─ index/index.vue                 首页
│  └─ machine-detail/machine-detail.vue  预约详情页
├─ static/                            静态资源
├─ uniCloud-aliyun/
│  ├─ cloudfunctions/                 云函数
│  │  ├─ getBookings/
│  │  ├─ getMachines/
│  │  ├─ initMachines/
│  │  └─ updateMachines/
│  └─ database/                       数据库调试文件
├─ App.vue
├─ main.js
├─ manifest.json
├─ pages.json
├─ uni.scss
├─ .gitignore
└─ README.md
```

## 技术栈

- `uni-app`
- `Vue 3`
- `JavaScript`
- `uniCloud`
- `HBuilderX`
- 云数据库（`machines`、`bookings` 集合）

## 运行环境

建议使用以下环境启动：

- `HBuilderX`
- 已开通并绑定 `uniCloud` 阿里云服务空间
- 浏览器端运行 H5，或运行到小程序 / App 端

## 启动方式

### 方式一：使用 HBuilderX 启动（推荐）

1. 使用 `HBuilderX` 打开项目文件夹 `bookroom`
2. 配置并绑定 `uniCloud` 服务空间
3. 右键 `uniCloud-aliyun/cloudfunctions` 上传云函数
4. 在云数据库中创建集合：
   - `machines`
   - `bookings`
5. 运行云函数 `initMachines` 初始化测试数据（可选）
6. 点击“运行”选择：
   - 运行到浏览器（H5）
   - 运行到小程序模拟器
   - 运行到 Android/iOS

### 方式二：作为 GitHub 项目查看

如果只是上传 GitHub 用于课程设计展示，推荐保留本项目源码、截图、README 与数据库说明即可。

## 数据库设计

### 1. machines 集合
建议字段：

- `id`：电脑编号
- `os`：操作系统
- `isFree`：是否空闲
- `bookings`：已预约时间段数组

### 2. bookings 集合
建议字段：

- `machineId`：电脑编号
- `time` 或 `bookingTime`：预约时间段
- `date`：预约日期

> 说明：当前项目中预约写入字段存在命名不完全统一的情况，课程设计展示时建议在答辩或文档中说明后续可进一步规范字段设计。

## 课程设计可写内容

你可以直接把本项目作为《Web 前端开发》《移动应用开发》《软件工程课程设计》一类课程设计项目，README 中可对应描述为：

### 课题名称
`基于 uni-app 与 uniCloud 的实验室预约系统设计与实现`

### 课题目标
- 实现实验室设备信息管理
- 实现预约流程管理
- 提高实验室资源使用效率
- 熟悉前后端一体化云开发流程

### 主要模块
- 实验室电脑展示模块
- 设备管理模块
- 预约管理模块
- 预约记录查询模块
- 云函数数据处理模块

## 已整理内容

本次整理主要包括：

- 以 `bookroom` 作为主项目保留
- 删除构建缓存文件，避免上传无关内容
- 新增 `.gitignore`，便于上传 GitHub
- 补充项目说明文档 `README.md`
- 去除一处重复的预约记录查询逻辑

## 上传 GitHub 建议

建议将仓库命名为：

- `lab-booking-system`
- `laboratory-reservation-system`
- `bookroom-course-design`

提交前建议确认：

- 不上传 `unpackage/` 构建产物
- 不上传 `.hbuilderx/` 本地配置
- 不上传无关测试项目或压缩包
- 在仓库首页放上系统截图

## 后续可优化方向

- 统一预约数据字段命名
- 完善机器信息修改后的云端同步
- 增加登录与身份区分
- 增加预约冲突校验
- 美化页面样式
- 增加课程设计截图与流程图

## 许可证

本项目用于课程设计与学习交流，可根据需要自行补充许可证说明。
