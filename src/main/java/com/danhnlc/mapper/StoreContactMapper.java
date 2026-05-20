package com.danhnlc.mapper;

import com.danhnlc.modal.StoreContact;
import com.danhnlc.payload.dto.store.StoreContactDto;

public class StoreContactMapper {
    public static StoreContactDto toStoreContactDto(StoreContact storeContact) {
        StoreContactDto storeContactDto = new StoreContactDto();
        storeContactDto.setAddress(storeContact.getAddress());
        storeContactDto.setPhone(storeContact.getPhone());
        storeContactDto.setEmail(storeContact.getEmail());
        return storeContactDto;
    }

    public static StoreContact toEntity(StoreContactDto storeContactDto) {
        StoreContact storeContact = new StoreContact();
        storeContact.setAddress(storeContactDto.getAddress());
        storeContact.setPhone(storeContactDto.getPhone());
        storeContact.setEmail(storeContactDto.getEmail());
        return storeContact;
    }

    public static void mergeIntoEntity(StoreContact entity, StoreContactDto dto) {
        if (dto.getAddress() != null) entity.setAddress(dto.getAddress());
        if (dto.getPhone() != null) entity.setPhone(dto.getPhone());
        if (dto.getEmail() != null) entity.setEmail(dto.getEmail());
    }
}
