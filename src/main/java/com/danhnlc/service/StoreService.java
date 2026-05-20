package com.danhnlc.service;

import java.util.List;

import com.danhnlc.modal.User;
import com.danhnlc.payload.dto.store.StoreDto;

public interface StoreService {
    StoreDto createStore(StoreDto storeDto, User user);

    StoreDto getStoreById(Long id);

    List<StoreDto> getAllStores();

    StoreDto getStoreByAdmin();

    StoreDto updateStore(Long id, StoreDto storeDto);
}
