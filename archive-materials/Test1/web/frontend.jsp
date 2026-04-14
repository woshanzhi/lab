<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>找回密码</title>
    <style>
        body {
            margin: 0;
            padding: 0;
            display: flex;
            justify-content: center;
            align-items: center;
            height: 100vh;
            background: #f9fbff;
            font-family: Arial, sans-serif;
        }
        .container {
            padding: 40px;
            max-width: 800px; /* 调整容器宽度 */
            background: #fff;
            border-radius: 8px;
            box-shadow: 0 2px 4px rgba(0, 0, 0, 0.1);
        }
        .container-title {
            display: flex;
            align-items: center;
            margin-bottom: 20px;
        }
        .container-title__split {
            background: #2b8dfd;
            height: 14px;
            width: 3px;
            margin-right: 10px;
        }
        .container-title__content {
            color: #000;
            font-family: PingFangSC-Semibold, Arial, sans-serif;
            font-size: 24px;
        }
        .input-account__input {
            margin-bottom: 18px;
            display: flex;
        }
        .input-account__input input {
            flex: 1;
            padding: 12px;
            border: 1px solid #ccc;
            border-radius: 4px;
            margin-right: 16px; /* 调整输入框之间的间距 */
        }
        .btn-area {
            text-align: center;
        }
        .btn-area__button {
            background: #2b8dfd;
            color: #fff;
            border: none;
            padding: 10px 20px;
            border-radius: 4px;
            cursor: pointer;
        }
        .btn-area__button[disabled] {
            background: #ccc;
            cursor: not-allowed;
        }
        .input-account__footer {
            text-align: center;
            color: #2b8dfd;
            font-size: 12px;
            cursor: pointer;
        }
    </style>
</head>
<body>
<div class="container">
    <div class="container-title">
        <div class="container-title__split"></div>
        <div class="container-title__content">找回密码</div>
    </div>
    <div class="container-inner">
        <div class="input-account">
            <div class="input-account__title-main">请输入账号</div>
            <div class="input-account__input qui-input">
                <input type="text" placeholder="QQ号/邮箱" autocomplete="on">
            </div>
        </div>
        <div class="btn-area">
            <button class="btn-area__button qui-button qui-button_primary qui-button_large">下一步</button>
        </div>
        <div class="input-account__footer">使用手机号找回密码</div>
    </div>
</div>
</body>
</html>
