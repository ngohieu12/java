package com.example.demo.request;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class LoginRequest {

    @NotBlank(message = "Vui lòng nhập tên đăng nhập.")
    @Pattern(regexp = "^[a-zA-Z0-9._]{3,50}$",
            message = "Tên đăng nhập chỉ gồm chữ cái, số, dấu chấm, gạch dưới và dài 3-50 ký tự.")
    private String username;

    @NotBlank(message = "Vui lòng nhập mật khẩu.")
    @Size(max = 100, message = "Mật khẩu không được vượt quá 100 ký tự.")
    private String password;

    /**
     * Override de tu dong trim khoang trang - Lombok khong sinh setter nay.
     */
    public void setUsername(String username) {
        this.username = username == null ? null : username.trim();
    }
}
