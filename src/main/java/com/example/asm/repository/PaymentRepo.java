package com.example.asm.repository;

import com.example.asm.model.Payment;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

@Repository
public interface PaymentRepo extends JpaRepository<Payment, Integer> {

    // 1. Tìm theo Phương thức (Method)
    @Query(value = "SELECT * FROM Payment WHERE method = ?1", nativeQuery = true)
    Page<Payment> searchByMethod(String method, Pageable pageable);

    // 2. Tìm theo Khoảng ngày (Min - Max)
    @Query(value = "SELECT * FROM Payment WHERE paymentDate BETWEEN ?1 AND ?2", nativeQuery = true)
    Page<Payment> searchByDateRange(String min, String max, Pageable pageable);
}