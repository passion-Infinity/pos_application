package com.danhnlc.service.impl;

import java.util.List;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import jakarta.persistence.EntityNotFoundException;

import com.danhnlc.domain.UserRole;
import com.danhnlc.exception.UserException;
import com.danhnlc.mapper.StoreMapper;
import com.danhnlc.modal.Store;
import com.danhnlc.modal.User;
import com.danhnlc.payload.dto.store.StoreDto;
import com.danhnlc.payload.dto.user.UserDto;
import com.danhnlc.repository.StoreRepository;
import com.danhnlc.repository.UserRepository;
import com.danhnlc.service.StoreService;
import com.danhnlc.service.UserService;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class StoreServiceImpl implements StoreService {

    private final StoreRepository storeRepository;
    private final UserRepository userRepository;
    private final UserService userService;

    @Override
    @Transactional
    public StoreDto createStore(StoreDto storeDto) throws UserException {
        UserDto currentUserDto = userService.getCurrentUser();
        Store store = StoreMapper.toEntity(storeDto);
        if (currentUserDto.getRole() == UserRole.ROLE_STORE_MANAGER) {
            User storeAdmin = userRepository.findById(currentUserDto.getId())
                    .orElseThrow(() -> new UserException("User not found"));
            store.setStoreAdmin(storeAdmin);
        }
        return StoreMapper.toDto(storeRepository.save(store));
    }

    @Override
    public StoreDto getStoreById(Long id) {
        Store store = storeRepository.findById(id).orElse(null);
        return StoreMapper.toDto(store);
    }

    @Override
    public List<StoreDto> getAllStores() {
        List<Store> stores = storeRepository.findAll();
        return stores.stream().map(StoreMapper::toDto).toList();
    }

    @Override
    public StoreDto getStoreByAdmin() throws UserException {
        UserDto user = userService.getCurrentUser();
        Store store = storeRepository.findByStoreAdminId(user.getId());
        return StoreMapper.toDto(store);
    }

    @Override
    @Transactional
    public StoreDto updateStore(Long id, StoreDto storeDto) {
        Store store = storeRepository.findById(id)
                .orElseThrow(() -> new EntityNotFoundException("Store not found with id: " + id));
        StoreMapper.updateEntity(store, storeDto);
        return StoreMapper.toDto(storeRepository.save(store));
    }

    @Override
    public StoreDto deleteStore(Long id) {
        Store store = storeRepository.findById(id)
                .orElseThrow(() -> new EntityNotFoundException("Store not found with id: " + id));
        storeRepository.delete(store);
        return StoreMapper.toDto(store);
    }

    @Override
    @Transactional(readOnly = true)
    public StoreDto getStoreByEmployee() throws UserException {
        UserDto currentUserDto = userService.getCurrentUser();
        User user = userRepository.findById(currentUserDto.getId())
                .orElseThrow(() -> new UserException("You don't have permission to access this store !"));
        if (user.getStore() == null) {
            throw new UserException("You are not assigned to any store !");
        }
        return StoreMapper.toDto(user.getStore());
    }

}
