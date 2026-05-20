package com.danhnlc.service;

import java.util.List;

import com.danhnlc.exception.UserException;
import com.danhnlc.payload.dto.store.StoreDto;

public interface StoreService {
    StoreDto createStore(StoreDto storeDto) throws UserException;

    StoreDto getStoreById(Long id);

    List<StoreDto> getAllStores();

    StoreDto getStoreByAdmin() throws UserException;

    StoreDto updateStore(Long id, StoreDto storeDto);

    StoreDto deleteStore(Long id);

    StoreDto getStoreByEmployee() throws UserException;
}
