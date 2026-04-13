package com.example.asm.repository;

import com.example.asm.model.AuditLog;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

@Repository
public interface AuditLogRepo extends JpaRepository<AuditLog, Integer> {

    // 1. Tìm kiếm theo Hành động (Action)
    @Query(value = "SELECT * FROM AuditLog WHERE action LIKE %?1%",
            countQuery = "SELECT count(*) FROM AuditLog WHERE action LIKE %?1%",
            nativeQuery = true)
    Page<AuditLog> searchByAction(String action, Pageable pageable);

    // 2. Tìm kiếm theo Đối tượng tác động (Target Type)
    @Query(value = "SELECT * FROM AuditLog WHERE timestamp BETWEEN ?1 AND ?2",
            countQuery = "SELECT count(*) FROM AuditLog WHERE timestamp BETWEEN ?1 AND ?2",
            nativeQuery = true)
    Page<AuditLog> searchByTimestampRange(String minDate, String maxDate, Pageable pageable);
}