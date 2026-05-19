package com.danhnlc.payload.response;

import com.danhnlc.payload.dto.user.UserDto;

import lombok.Data;

@Data
public class AuthResponse {
    private String token;
    private String message;
    private UserDto user;
}
