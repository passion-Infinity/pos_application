package com.danhnlc.payload.dto.user;

import com.danhnlc.domain.UserRole;

import lombok.Data;

@Data
public class CreateUserDto {
    public String email;
    public String password;
    public String fullName;
    public String phone;
    public UserRole role;
}
