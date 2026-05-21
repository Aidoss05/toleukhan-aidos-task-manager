package com.aidos.toleukhanaidostaskmanager.repository;

import com.aidos.toleukhanaidostaskmanager.entity.ToleukhanAidosCategory;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ToleukhanAidosCategoryRepository
        extends JpaRepository<ToleukhanAidosCategory, Long> {
}