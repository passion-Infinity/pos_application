package com.danhnlc.service;

import java.util.List;

import com.danhnlc.exception.UserException;
import com.danhnlc.modal.User;

public interface UserService {
    User getUserFromToken(String token) throws UserException;

    User getCurrentUser() throws UserException;

    User getUserByEmail(String email) throws UserException;

    User getUserById(Long id) throws UserException;

    List<User> getAllUsers();
}
