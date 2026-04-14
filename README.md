# 仓库说明

本仓库已整理为以下结构：

- `bookroom/`：当前主项目，实验室预约系统，建议作为课程设计最终展示项目
- `archive-materials/`：历史实验、备用代码、旧版本项目归档，不参与当前项目运行

## 如何运行主项目

请不要直接运行仓库根目录中的其他旧项目，当前应运行的项目是：

- `bookroom`

推荐启动方式：

1. 使用 `HBuilderX` 打开 `bookroom` 文件夹
2. 绑定 `uniCloud` 阿里云服务空间
3. 上传 `uniCloud-aliyun/cloudfunctions` 下的云函数
4. 在云数据库中创建：
   - `machines`
   - `bookings`
5. 如需初始化测试数据，运行云函数 `initMachines`
6. 运行到浏览器 H5 或其他目标平台

## 目录说明

```text
lab/
├─ bookroom/            主项目（实验室预约系统）
├─ archive-materials/   其他历史项目归档
└─ README.md            仓库总说明
```

## 说明

如果你要上传到 GitHub，建议把整个 `lab` 作为仓库上传，这样：

- `bookroom` 作为主展示项目
- 其他文件统一归档，不影响查看
- 老师或同学打开仓库时，一眼就能看到主项目入口
