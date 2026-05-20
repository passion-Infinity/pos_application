package com.danhnlc.payload.dto.user;

import java.time.LocalDateTime;

import com.danhnlc.domain.UserRole;
import com.danhnlc.payload.dto.store.StoreDto;

import lombok.Data;

@Data
public class UserDto {
    private Long id;
    private String fullName;
    private String email;
    private String phone;
    private UserRole role;
    private StoreDto store;
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;
    private LocalDateTime lastLogin;
}
