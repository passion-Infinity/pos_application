package com.danhnlc.payload.dto.user;

import com.danhnlc.domain.UserRole;

import lombok.Data;

@Data
public class CreateUserDto {
    private String email;
    private String password;
    private String fullName;
    private String phone;
    private UserRole role;
}
