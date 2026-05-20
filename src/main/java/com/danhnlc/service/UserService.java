package com.danhnlc.service;

import java.util.List;

import com.danhnlc.exception.UserException;
import com.danhnlc.payload.dto.user.UserDto;

public interface UserService {
    UserDto getUserFromToken(String token) throws UserException;

    UserDto getCurrentUser() throws UserException;

    UserDto getUserByEmail(String email) throws UserException;

    UserDto getUserById(Long id) throws UserException;

    List<UserDto> getAllUsers();
}
