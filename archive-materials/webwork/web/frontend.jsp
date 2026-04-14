<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>登录注册界面</title>
    <link rel="stylesheet" href="./cssfrontend.css">
    <script src="https://code.jquery.com/jquery-3.6.0.min.js"></script>
    <script type="text/javascript">
        function checkForm() {
            var username = document.getElementById("username").value;
            var password = document.getElementById("password").value;
            var valid = true;

            // Clear previous error messages
            document.getElementById("usernameError").innerHTML = "";
            document.getElementById("passwordError").innerHTML = "";

            if (username == null || username == "") {
                document.getElementById("usernameError").innerHTML = "用户名不能为空";
                valid = false;
            }
            if (password == null || password == "") {
                document.getElementById("passwordError").innerHTML = "密码不能为空";
                valid = false;
            }

            return valid;
        }

        $(document).ready(function(){
            $("#login").addClass("active");
        });

        function toLogin() {
            if (checkForm()) {
                document.getElementById("loginForm").submit();
            }
        }
    </script>
</head>
<body>
<div class="ewm_box">
    <div class="top_line"></div>
    <div class="ewm_img_box"><img src="static/yuanshen.jpeg"></div>
    <p>让我吃吃爱情的苦<br>我才不是山治</p>
</div>
<div class="loginContainer">
    <div>
        <div style="display:flex;flex-direction:column;justify-content:center;align-items:center;">
            <div>
                <img src="static/name.png">
            </div>
            <p id="schoolTips">统一身份认证平台</p>
        </div>
    </div>
    <div class="loginBox">
        <!-- Login Tabs -->
        <div class="tabs clearfix">
            <div class="goodsDetailTab active" onclick="selectLogin('1')">
                <span>账号密码登录</span>
            </div>
        </div>

        <!-- Login Form -->
        <div class="box" id="login">
            <form id="loginForm" action="/login" method="post">
                <div class="row">
                    <label for="username">用户名:</label>
                    <input id="username" name="username" type="text" placeholder="请输入用户名" autocomplete="off">
                    <div id="usernameError" style="color: red;"></div> <!-- 用户名错误消息 -->
                </div>
                <div class="row">
                    <label for="password">密码:</label>
                    <input id="password" name="password" type="password" placeholder="请输入密码" autocomplete="off">
                    <div id="passwordError" style="color: red;"></div> <!-- 密码错误消息 -->
                </div>
                <div class="row btn-row">
                    <input class="btn-submit" type="button" value="登录" onclick="toLogin()">
                </div>
                <!-- 显示来自服务器的错误消息 -->
                <div id="serverError" style="color: red;">
                    <% String errorMsg = (String) request.getAttribute("error_msg"); %>
                    <%= errorMsg != null ? errorMsg : "" %>
                </div>
                <input type="hidden" name="captcha" value="">
                <input type="hidden" name="lt" value="LT-871951-Lx09RYYqZmdeqGGZx0fegdc2KxijwL-cas01.example.org">
                <input type="hidden" name="execution" value="e1s1">
                <input type="hidden" name="_eventId" value="submit">
            </form>
        </div>

        <!-- Forgot Password and Common Questions Links -->
        <div class="wjmmLink">
            <a href="forget.jsp" class="left-link">忘记密码？</a>
            <a href="register.jsp" class="right-link">注册</a>
        </div>

        <!-- App and WeChat Login -->
        <div id="imglogin" class="imglogin" style="display: none;">
            <div class="ewm">
                <div class="codeBox" id="qrcode" style="display: none;"></div>
                <div id="appDiv">
                    <img width="100%" id="appimg" alt="" src="">
                </div>
                <div id="qrDiv" style="display:none;"></div>
                <div id="app_way" style="display: none">

                </div>
                <input type="hidden" id="uuid" value="">
                <div id="bg" style="display: none;"></div>
                <div>
                </div>
            </div>
        </div>

        <!-- QQ and SMS Login Buttons -->
        <div id="login_qq">
            <div class="sidebar-content">
                <div id="list-languages"></div>
            </div>
        </div>
    </div>
</div>

</body>
</html>
