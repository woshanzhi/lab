<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<!DOCTYPE html>
<html lang="en">

<head>
    <script type="text/javascript" src="jiance.js"></script>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>yuanyuc</title>
    <link rel="stylesheet" href="./registercss.css">
    <script>
        function checkPasswordMatch() {
            var password = document.getElementById("UserPwd").value;
            var confirmPassword = document.getElementById("UserPwd1").value;

            if (password != confirmPassword) {
                document.getElementById("confirmPasswordError").innerHTML = "确认密码与密码不匹配";
            } else {
                document.getElementById("confirmPasswordError").innerHTML = "";
            }
        }

        function validate() {
            var name = document.forms[0].userName.value;
            var pwd = document.forms[0].UserPwd.value;
            var pwd1 = document.forms[0].UserPwd1.value;
            var phone = document.forms[0].UserPhone.value;
            var accept = document.forms[0].accept.checked;

            var reg1 = /^[\u4e00-\u9fa5a-zA-Z]{2,7}$/; // 中文或字母，2到7个字符
            var reg2 = /^\d{6}$/; // 6位数字
            var reg3 = /^[0-9]{11}$/; // 11位数字

            if (name.length <= 0) {
                alert("请输入姓名！");
                return false;
            } else if (!reg1.test(name)) {
                alert("姓名格式不正确，请输入2到7个汉字或字母！");
                return false;
            } else if (pwd.length < 6) {
                alert("密码长度必须是6位数字！");
                return false;
            } else if (!reg2.test(pwd)) {
                alert("密码格式不正确，必须是6位数字！");
                return false;
            } else if (pwd != pwd1) {
                alert("两次密码输入不一致！");
                return false;
            } else if (!reg3.test(phone)) {
                alert("电话号码格式不正确，请输入11位数字！");
                return false;
            } else if (!accept) {
                alert("请阅读并同意用户使用协议！");
                return false;
            } else {
                return true;
            }
        }

        function showHint(element, message) {
            var hintElement = element.nextElementSibling;
            hintElement.innerHTML = message;
            hintElement.style.display = 'block';
        }

        function hideHint(element) {
            var hintElement = element.nextElementSibling;
            hintElement.innerHTML = '';
            hintElement.style.display = 'none';
        }
    </script>
    <style>
        .hint {
            display: none;
            color: red;
            font-size: 12px;
            margin-left: 10px; /* 调整提示信息与输入框之间的距离 */
        }
    </style>
</head>

<body>
<form action="/register" method="post" onsubmit="return validate();">
    <meta charset="UTF-8">
    <table border="0" align="center" width="50%">
        <tr>
            <td class="ct" colspan="2" style="font-size:larger; text-align:center; height:40px;">
                填写注册信息
            </td>
        </tr>
        <tr>
            <td class="a_r">姓名:*</td>
            <td>
                <input type="text" name="userName" placeholder="请输入真实姓名" pattern="[a-zA-Z\u4e00-\u9fa5]{2,7}" required
                       onfocus="showHint(this, '请输入2到7个汉字或字母')" onblur="hideHint(this)">
                <div class="hint"></div>
            </td>
        </tr>
        <tr>
            <td class="a_r">性别:</td>
            <td>
                <input type="radio" name="UserSex" value="男" checked>男
                <input type="radio" name="UserSex" value="女">女
            </td>
        </tr>
        <tr>
            <td class="a_r">出生日期:</td>
            <td>
                <input type="date" name="UserDOB" onfocus="showHint(this, '请输入您的出生日期')" onblur="hideHint(this)">
                <div class="hint"></div>
            </td>
        </tr>
        <tr>
            <td class="a_r">学校：</td>
            <td>
                <input type="text" name="stuSchool" onfocus="showHint(this, '请输入您的学校名称')" onblur="hideHint(this)">
                <div class="hint"></div>
            </td>
        </tr>
        <tr>
            <td class="a_r">专业：</td>
            <td>
                <select name="stuSelect2" onfocus="showHint(this, '请选择您的专业')" onblur="hideHint(this)">
                    <option selected>计算机科学与技术</option>
                    <option>网络工程</option>
                    <option>物联网工程</option>
                    <option>应用数学</option>
                </select>
                <div class="hint"></div>
            </td>
        </tr>
        <tr>
            <td class="a_r">密码:*</td>
            <td>
                <input type="password" id="UserPwd" name="UserPwd" placeholder="设置登录密码，6位数字" pattern="\d{6}" maxlength="6" required
                       onfocus="showHint(this, '密码必须是6位数字')" onblur="hideHint(this)">
                <div class="hint"></div>
            </td>
        </tr>
        <tr>
            <td class="a_r">确认密码:*</td>
            <td>
                <input type="password" id="UserPwd1" name="UserPwd1" placeholder="请再次输入密码" required
                       oninput="checkPasswordMatch()" onfocus="showHint(this, '请再次输入密码以确认')" onblur="hideHint(this)">
                <div id="confirmPasswordError" style="color: red;"></div>
                <div class="hint"></div>
            </td>
        </tr>
        <tr>
            <td class="a_r">年龄:</td>
            <td>
                <input type="number" min="18" max="30" name="UserAge" placeholder="请输入年龄" onfocus="showHint(this, '请输入您的年龄（18-30岁）')" onblur="hideHint(this)">
                <div class="hint"></div>
            </td>
        </tr>
        <tr>
            <td class="a_r">联系电话:*</td>
            <td>
                <input type="tel" name="UserPhone" placeholder="请填写常用电话" pattern="[0-9]{11}" required
                       onfocus="showHint(this, '请输入11位电话号码')" onblur="hideHint(this)">
                <div class="hint"></div>
            </td>
        </tr>
        <tr>
            <td class="a_r">基本情况：</td>
            <td>
                <textarea name="userBasicInfo" cols="20" rows="5" style="border-radius:5%;" placeholder="请输入您的基本情况"
                          onfocus="showHint(this, '请输入您的基本情况')" onblur="hideHint(this)"></textarea>
                <div class="hint"></div>
            </td>
        </tr>
        <tr>
            <td class="ct" colspan="2" style="text-align:center; height:40px;">
                <input type="checkbox" name="accept" value="yes" required>
                <a href="https://www.hnfnu.edu.cn/">我已阅读并同意接受用户使用协议</a>
            </td>
        </tr>
        <tr>
            <td style="text-align:right"><input type="submit" value="确认"></td>
            <td style="text-align:left"><input type="reset" value="取消"></td>
        </tr>
        <tr>
            <td colspan="2" style="text-align:right;">
                <a href="frontend.jsp">已有账号？点击登录</a>
            </td>
        </tr>
    </table>
</form>
</body>

</html>
