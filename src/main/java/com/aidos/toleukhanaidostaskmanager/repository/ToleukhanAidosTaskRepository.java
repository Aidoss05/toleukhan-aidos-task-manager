package com.aidos.toleukhanaidostaskmanager.repository;

import com.aidos.toleukhanaidostaskmanager.entity.ToleukhanAidosTask;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ToleukhanAidosTaskRepository
        extends JpaRepository<ToleukhanAidosTask, Long> {
}