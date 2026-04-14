function validate() {
    var name = document.forms[0].username.value;
    var userPwd = document.forms[0].userPwd.value;
    var userPwd1 = document.forms[0].userPwd1.value;
    var accept = document.forms[0].accept.checked;
    var reg1 = /^[a-zA-Z]\w*/; // 修正正则表达式，增加结束锚点$

    if (name.length <= 0) {
        alert("用户名不能为空!");
    } else if (!reg1.test(name)) {
        alert("用户名格式不正确!");
    } else if (userPwd.length < 6) {
        alert("密码长度必须大于等于6!");
    } else if (userPwd !== userPwd1) { // 修改Pwd为pwd进行比较
        alert("两次密码不一致!");
    } else if (!accept) {
        alert("您需仔细阅读并同意接受用户使用协议!");
    } else {
        document.forms[0].submit();
    }
}