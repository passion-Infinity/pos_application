package com.danhnlc.service;

import com.danhnlc.exception.UserException;
import com.danhnlc.payload.dto.user.CreateUserDto;
import com.danhnlc.payload.dto.user.UserDto;
import com.danhnlc.payload.response.AuthResponse;

public interface AuthService {
    AuthResponse signup(CreateUserDto userDto) throws UserException;

    AuthResponse login(UserDto userDto) throws UserException;
}
