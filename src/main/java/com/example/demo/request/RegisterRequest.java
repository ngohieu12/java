package com.example.demo.request;

import jakarta.validation.constraints.*;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class RegisterRequest {

    @NotBlank(message = "Vui lòng nhập họ và tên.")
    @Size(min = 2, max = 100, message = "Họ và tên phải từ 2-100 ký tự.")
    @Pattern(regexp = "^[\\p{L}\\s]+$", message = "Họ và tên chỉ được chứa chữ cái và khoảng trắng.")
    private String fullName;

    @NotBlank(message = "Vui lòng nhập email.")
    @Email(message = "Email không đúng định dạng.")
    @Size(max = 100, message = "Email không được vượt quá 100 ký tự.")
    private String email;

    @NotBlank(message = "Vui lòng nhập tên đăng nhập.")
    @Pattern(regexp = "^[a-zA-Z0-9._]{3,20}$", message = "Tên đăng nhập chỉ gồm chữ cái, số, dấu chấm, gạch dưới và dài 3-20 ký tự.")
    @Size(min = 3, max = 20, message = "Tên đăng nhập phải từ 3-20 ký tự.")
    private String username;

    @NotBlank(message = "Vui lòng nhập mật khẩu.")
    @Size(min = 6, max = 100, message = "Mật khẩu phải từ 6-100 ký tự.")
    @Pattern(regexp = "^(?=.*[a-z])(?=.*[A-Z])(?=.*\\d).+$", message = "Mật khẩu phải chứa ít nhất 1 chữ hoa, 1 chữ thường và 1 số.")
    private String password;

    @NotBlank(message = "Vui lòng xác nhận mật khẩu.")
    private String confirmPassword;

    // Custom setters for data cleaning
    public void setFullName(String fullName) {
        this.fullName = fullName == null ? null : fullName.trim();
    }

    public void setEmail(String email) {
        this.email = email == null ? null : email.trim().toLowerCase();
    }

    public void setUsername(String username) {
        this.username = username == null ? null : username.trim().toLowerCase();
    }
}