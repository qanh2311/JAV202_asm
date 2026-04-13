package com.example.asm.repository;

import com.example.asm.model.Reservation;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

@Repository
public interface ReservationRepo extends JpaRepository<Reservation, Integer> {

    // Tìm kiếm theo ID Người dùng
    @Query(value = "SELECT * FROM Reservation WHERE user_id = ?1",
            countQuery = "SELECT count(*) FROM Reservation WHERE user_id = ?1",
            nativeQuery = true)
    Page<Reservation> searchByUserId(Integer userId, Pageable pageable);

    // Tìm kiếm theo khoảng ngày (Min-Max)
    @Query(value = "SELECT * FROM Reservation WHERE reservationDate BETWEEN ?1 AND ?2",
            countQuery = "SELECT count(*) FROM Reservation WHERE reservationDate BETWEEN ?1 AND ?2",
            nativeQuery = true)
    Page<Reservation> searchByDateRange(String min, String max, Pageable pageable);
}