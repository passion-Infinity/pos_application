package com.danhnlc.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.danhnlc.modal.Store;

public interface StoreRepository extends JpaRepository<Store, Long> {
    Store findByStoreAdminId(Long storeAdminId);
}
