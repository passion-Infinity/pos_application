package com.danhnlc.payload.dto.store;

import java.time.LocalDateTime;

import com.danhnlc.domain.StoreStatus;
import com.danhnlc.payload.dto.user.UserDto;

import lombok.Data;

@Data
public class StoreDto {
    private Long id;

    private String branch;

    private UserDto storeAdmin;

    private String description;

    private String storeType;

    private StoreStatus status;

    private StoreContactDto contact;

    private LocalDateTime createdAt;

    private LocalDateTime updatedAt;
}
