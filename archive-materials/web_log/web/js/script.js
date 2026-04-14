

function togglePasswordVisibility(passwordFieldId, iconId) {
    var passwordInput = document.getElementById(passwordFieldId);
    var icon = document.getElementById(iconId);
    if (passwordInput.type === "password") {
        passwordInput.type = "text";
        icon.classList.remove("fa-eye");
        icon.classList.add("fa-eye-slash");
    } else {
        passwordInput.type = "password";
        icon.classList.remove("fa-eye-slash");
        icon.classList.add("fa-eye");
    }
}

document.addEventListener("DOMContentLoaded", function () {
    const loginForm = document.getElementById("signing-form");
    const registrationForm = document.getElementById("register-form");

    if (loginForm) {
        loginForm.addEventListener("submit", function (event) {
            validateForm(event, loginForm);
        });

        const inputs = loginForm.querySelectorAll("input[required]");
        inputs.forEach(input => {
            input.addEventListener("input", function () {
                checkInput(input, loginForm);
            });
        });
    }

    if (registrationForm) {
        registrationForm.addEventListener("submit", function (event) {
            validateForm(event, registrationForm);
        });

        const inputs = registrationForm.querySelectorAll("input[required]");
        inputs.forEach(input => {
            input.addEventListener("input", function () {
                checkInput(input, registrationForm);
            });
        });

        const password1 = document.getElementById("password1");
        const password2 = document.getElementById("password2");

        password1.addEventListener("input", function () {
            validatePassword();
            checkInput(password1, registrationForm);
        });

        password2.addEventListener("input", function () {
            validatePassword();
            checkInput(password2, registrationForm);
        });

        const checkbox = registrationForm.querySelector("input[type='checkbox'][required]");
        if (checkbox) {
            checkbox.addEventListener("change", function () {
                checkCheckbox(checkbox, registrationForm);
            });
        }
    }
});

function validatePassword() {
    const password1 = document.getElementById("password1").value;
    const password2 = document.getElementById("password2").value;
    const submitButton = document.getElementById("registration");

    const criteriaValid = checkPasswordCriteria(password1);
    const passwordsMatch = password1 === password2;

    const passwordMessage = document.getElementById("password-message");
    const passwordMismatchMessage = document.getElementById("password2-error");

    if (!criteriaValid) {
        passwordMessage.style.color = "red";
    } else {
        passwordMessage.style.color = "";
    }

    if (!passwordsMatch) {
        passwordMismatchMessage.textContent = "密码不一致";
        passwordMismatchMessage.classList.add("error-message-visible");
    } else {
        passwordMismatchMessage.textContent = "";
        passwordMismatchMessage.classList.remove("error-message-visible");
    }

    submitButton.disabled = !criteriaValid || !passwordsMatch;
}

function checkPasswordCriteria(password) {
    const minChar = document.getElementById("minChar");
    const number = document.getElementById("number");
    const lowercase = document.getElementById("lowercase");
    const specialChar = document.getElementById("specialChar");
    const uppercase = document.getElementById("uppercase");

    const regexMinChar = /.{8,}/;
    const regexNumber = /[0-9]/;
    const regexLowercase = /[a-z]/;
    const regexSpecialChar = /[^A-Za-z0-9]/;
    const regexUppercase = /[A-Z]/;

    let isValid = true;

    if (regexMinChar.test(password)) {
        minChar.classList.add("valid-criteria");
        minChar.classList.remove("invalid-criteria");
    } else {
        minChar.classList.remove("valid-criteria");
        minChar.classList.add("invalid-criteria");
        isValid = false;
    }

    if (regexNumber.test(password)) {
        number.classList.add("valid-criteria");
        number.classList.remove("invalid-criteria");
    } else {
        number.classList.remove("valid-criteria");
        number.classList.add("invalid-criteria");
        isValid = false;
    }

    if (regexLowercase.test(password)) {
        lowercase.classList.add("valid-criteria");
        lowercase.classList.remove("invalid-criteria");
    } else {
        lowercase.classList.remove("valid-criteria");
        lowercase.classList.add("invalid-criteria");
        isValid = false;
    }

    if (regexSpecialChar.test(password)) {
        specialChar.classList.add("valid-criteria");
        specialChar.classList.remove("invalid-criteria");
    } else {
        specialChar.classList.remove("valid-criteria");
        specialChar.classList.add("invalid-criteria");
        isValid = false;
    }

    if (regexUppercase.test(password)) {
        uppercase.classList.add("valid-criteria");
        uppercase.classList.remove("invalid-criteria");
    } else {
        uppercase.classList.remove("valid-criteria");
        uppercase.classList.add("invalid-criteria");
        isValid = false;
    }

    return isValid;
}

function validateForm(event, form) {
    const inputs = form.querySelectorAll("input[required]");
    const checkboxes = form.querySelectorAll("input[type='checkbox'][required]");
    let isValid = true;

    inputs.forEach(input => {
        if (!input.value.trim()) {
            showError(input, "内容不能为空");
            isValid = false;
        } else {
            showSuccess(input);
        }
    });

    checkboxes.forEach(checkbox => {
        if (!checkbox.checked) {
            showError(checkbox, "必须同意条款");
            isValid = false;
        } else {
            showSuccess(checkbox);
        }
    });

    if (!isValid) {
        event.preventDefault();
        disableSubmitButton(form);
    } else {
        enableSubmitButton(form);
    }
}

function checkInput(input, form) {
    if (input.value.trim()) {
        showSuccess(input);
    } else {
        showError(input, "内容不能为空");
    }

    const isValid = Array.from(form.querySelectorAll("input[required]"))
        .every(input => input.value.trim());

    if (isValid && isCheckboxesValid(form)) {
        enableSubmitButton(form);
    } else {
        disableSubmitButton(form);
    }
}

function isCheckboxesValid(form) {
    const checkboxes = form.querySelectorAll("input[type='checkbox'][required]");
    return Array.from(checkboxes).every(checkbox => checkbox.checked);
}

function showError(input, message) {
    const errorId = input.id + "-error";
    const errorSpan = document.getElementById(errorId);
    const iconId = input.id + "-icon";
    const icon = document.getElementById(iconId);

    if (errorSpan) {
        input.classList.add("error");
        errorSpan.textContent = message;
        errorSpan.classList.add("error-message-visible");
        if (icon) {
            icon.classList.remove("fa-check");
            icon.classList.add("fa-times");
            icon.classList.add("icon-error");
        }
    }
}

function showSuccess(input) {
    const errorId = input.id + "-error";
    const errorSpan = document.getElementById(errorId);
    const iconId = input.id + "-icon";
    const icon = document.getElementById(iconId);

    if (errorSpan) {
        input.classList.remove("error");
        errorSpan.textContent = "";
        errorSpan.classList.remove("error-message-visible");
        if (icon) {
            icon.classList.remove("fa-times");
            icon.classList.add("fa-check");
            icon.classList.remove("icon-error");
            icon.classList.add("icon-success");
        }
    }
}

function disableSubmitButton(form) {
    const submitButton = form.querySelector(".form-submit");
    submitButton.disabled = true;
    submitButton.classList.add("disabled-button");
}

function enableSubmitButton(form) {
    const submitButton = form.querySelector(".form-submit");
    submitButton.disabled = false;
    submitButton.classList.remove("disabled-button");
}


function showError(input, message) {
    const errorId = input.id + "-error";
    const errorSpan = document.getElementById(errorId);
    const iconId = input.id + "-icon";
    const icon = document.getElementById(iconId);

    if (errorSpan) {
        input.classList.add("error");
        errorSpan.textContent = message;
        errorSpan.classList.add("error-message-visible");
        if (icon) {
            icon.classList.remove("fa-check");
            icon.classList.add("fa-times");
            icon.classList.add("icon-error");
        }
    }
}

function showSuccess(input) {
    const errorId = input.id + "-error";
    const errorSpan = document.getElementById(errorId);
    const iconId = input.id + "-icon";
    const icon = document.getElementById(iconId);

    if (errorSpan) {
        input.classList.remove("error");
        errorSpan.textContent = "";
        errorSpan.classList.remove("error-message-visible");
        if (icon) {
            icon.classList.remove("fa-times");
            icon.classList.add("fa-check");
            icon.classList.remove("icon-error");
            icon.classList.add("icon-success");
        }
    }
}

function disableSubmitButton(form) {
    const submitButton = form.querySelector(".form-submit");
    submitButton.disabled = true;
    submitButton.classList.add("disabled-button");
}

function enableSubmitButton(form) {
    const submitButton = form.querySelector(".form-submit");
    submitButton.disabled = false;
    submitButton.classList.remove("disabled-button");
}
