package com.danhnlc.mapper;

import com.danhnlc.modal.Store;
import com.danhnlc.payload.dto.store.StoreDto;

public class StoreMapper {
    public static StoreDto toDto(Store store) {
        StoreDto storeDto = new StoreDto();
        storeDto.setId(store.getId());
        storeDto.setBranch(store.getBranch());
        storeDto.setDescription(store.getDescription());
        storeDto.setStoreType(store.getStoreType());
        storeDto.setStatus(store.getStatus());
        storeDto.setStoreAdmin(store.getStoreAdmin() != null
                ? UserMapper.toDTO(store.getStoreAdmin())
                : null);
        storeDto.setContact(
                store.getContact() != null
                        ? StoreContactMapper.toStoreContactDto(store.getContact())
                        : null);
        storeDto.setCreatedAt(store.getCreatedAt());
        storeDto.setUpdatedAt(store.getUpdatedAt());

        return storeDto;
    }

    public static Store toEntity(StoreDto storeDto) {
        Store store = new Store();
        store.setBranch(storeDto.getBranch());
        store.setDescription(storeDto.getDescription());
        store.setStoreType(storeDto.getStoreType());
        store.setStatus(storeDto.getStatus());
        if (storeDto.getStoreAdmin() != null) {
            store.setStoreAdmin(UserMapper.toEntity(storeDto.getStoreAdmin()));
        }
        if (storeDto.getContact() != null) {
            store.setContact(StoreContactMapper.toEntity(storeDto.getContact()));
        }
        return store;
    }

    public static void updateEntity(Store store, StoreDto dto) {
        if (dto.getBranch() != null)
            store.setBranch(dto.getBranch());

        if (dto.getDescription() != null)
            store.setDescription(dto.getDescription());

        if (dto.getStoreType() != null)
            store.setStoreType(dto.getStoreType());

        if (dto.getStatus() != null)
            store.setStatus(dto.getStatus());

        if (dto.getContact() != null)
            StoreContactMapper.mergeIntoEntity(store.getContact(), dto.getContact());
    }
}
