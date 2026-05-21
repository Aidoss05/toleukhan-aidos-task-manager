package com.aidos.toleukhanaidostaskmanager.repository;

import com.aidos.toleukhanaidostaskmanager.entity.ToleukhanAidosUser;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ToleukhanAidosUserRepository
        extends JpaRepository<ToleukhanAidosUser, Long> {

    Page<ToleukhanAidosUser> findByNameContainingIgnoreCase(
            String name,
            Pageable pageable
    );
}