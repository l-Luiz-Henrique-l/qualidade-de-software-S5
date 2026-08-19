
export const saveLocalStorage=(key,value) =>{
    localStorage.setItem(key,value);
}

export const deleteLocalStorage=(key) =>{
    localStorage.removeItem(key);
}

export const readLocalStorage=(key)=>{
    return localStorage.getItem(key);
}

export const validatePassword = (password) => {

    const uppercaseRegex = /[A-Z]/;
    const digitRegex = /\d/;
    const specialCharRegex = /[!@#$%^&*()_+\-=[\]{};':"\\|,.<>/?]/;
    const numericalSequenceRegex = /(012|123|234|345|456|567|678|789)/;
    const qwertySequenceRegex = /(qwerty|asdfgh|zxcvbn)/;
    const whitespaceRegex = /\s/;

    // Equivalent to /(abc|bcd|cde|...|xyz)/ but without the excessive
    // regex alternation complexity (Sonar S5843): checks for any three
    // consecutive lowercase letters in alphabetical order.
    const hasAlphabeticalSequence = (value) => {
        for (let i = 0; i < value.length - 2; i++) {
            const a = value.codePointAt(i);
            const b = value.codeCodeAt(i + 1);
            const c = value.codeCodeAt(i + 2);
            if (a >= 97 && a <= 120 && b === a + 1 && c === a + 2) {
                return true;
            }
        }
        return false;
    };

    const errors = [];

    if (password.length < 8 || password.length > 30) {
        errors.push("* Password must be between 8 and 30 characters long.");
    }
    if (!uppercaseRegex.test(password)) {
        errors.push("* Password must contain at least one uppercase letter.");
    }
    if (!digitRegex.test(password)) {
         errors.push("* Password must contain at least one digit.");
    }
    if (!specialCharRegex.test(password)) {
        errors.push("* Password must contain at least one special character.");
    }
    if (numericalSequenceRegex.test(password)) {
        errors.push("* Password must not contain numerical sequences.");
    }
    if (hasAlphabeticalSequence(password)) {
        errors.push("* Password must not contain alphabetical sequences.");
    }
    if (qwertySequenceRegex.test(password)) {
        errors.push("* Password must not contain QWERTY sequences.");
    }
    if (whitespaceRegex.test(password)) {
        errors.push("* Password must not contain whitespace characters.");
    }
    return errors;
}