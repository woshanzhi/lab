window.onload = function() {
    var usernameInput = document.querySelector('input[name="username"]');
    var passwordInput = document.querySelector('input[name="password"]');
    var confirmPasswordInput = document.querySelector('input[name="password1"]');
    var errorMessages = document.getElementById('errorMessages');

    function showError(input, message) {
        input.classList.add('error');
        errorMessages.innerHTML = message;
        errorMessages.style.display = 'block';
    }

    function hideError(input) {
        input.classList.remove('error');
        errorMessages.innerHTML = '';
        errorMessages.style.display = 'none';
    }

    function validateUsername(event) {
        var regex = /^[a-zA-Z][a-zA-Z0-9]{1,9}$/;
        if (!regex.test(event.target.value)) {
            showError(event.target, '用户名必须由字母开头，后跟字母或数字，长度是2-10个字符！');
        } else {
            hideError(event.target);
        }
    }

    function validatePassword(event) {
        var regex = /^\d{6}$/;
        if (!regex.test(event.target.value)) {
            showError(event.target, '密码必须是6位数字！');
        } else {
            hideError(event.target);
        }
    }

    function validateConfirmPassword(event) {
        if (passwordInput.value !== confirmPasswordInput.value) {
            showError(event.target, '确认密码必须与密码字段相同！');
        } else {
            hideError(event.target);
        }
    }

    usernameInput.addEventListener('input', validateUsername);
    passwordInput.addEventListener('input', validatePassword);
    confirmPasswordInput.addEventListener('input', validateConfirmPassword);
};