package com.pksa.student_registraion.dto;

import static com.pksa.student_registraion.constant.StudentConstant.RegularExpressionConstant.EMAIL_REGEX;
import static com.pksa.student_registraion.constant.StudentConstant.RegularExpressionConstant.PASSWORD_REGEX;
import static com.pksa.student_registraion.constant.StudentConstant.ValidationConstant.EMAIL_INVALID_MESSAGE;
import static com.pksa.student_registraion.constant.StudentConstant.ValidationConstant.PASSWORD_COMPLEXITY_MESSAGE;
import static com.pksa.student_registraion.constant.StudentConstant.ValidationConstant.PASSWORD_LENGTH_MESSAGE;

import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;

public class ChangePassword {
    @Pattern(regexp = EMAIL_REGEX, message = EMAIL_INVALID_MESSAGE)
    private String userEmail;

    @Size(min = 8, message = PASSWORD_LENGTH_MESSAGE)
    @Pattern(regexp = PASSWORD_REGEX, message = PASSWORD_COMPLEXITY_MESSAGE)
    private String cpassword;

    @Size(min = 8, message = PASSWORD_LENGTH_MESSAGE)
    @Pattern(regexp = PASSWORD_REGEX, message = PASSWORD_COMPLEXITY_MESSAGE)
    private String repeatePassword; // Updated field name

    public ChangePassword(String userEmail, String cpassword, String repeatePassword) {
        this.userEmail = userEmail;
        this.cpassword = cpassword;
        this.repeatePassword = repeatePassword;
    }

    public String getUserEmail() {
        return userEmail;
    }

    public void setUserEmail(String userEmail) {
        this.userEmail = userEmail;
    }

    public String getCpassword() {
        return cpassword;
    }

    public void setCpassword(String cpassword) {
        this.cpassword = cpassword;
    }

    public String getRepeatePassword() {  // Keep this method name
        return repeatePassword;
    }

    public void setRepeatePassword(String repeatePassword) {
        this.repeatePassword = repeatePassword;
    }

    @Override
    public String toString() {
        return "ChangePassword [cpassword=" + cpassword + ", repeatePassword=" + repeatePassword + "]";
    }
}


