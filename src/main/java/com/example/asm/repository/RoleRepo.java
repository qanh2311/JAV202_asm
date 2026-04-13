package com.example.asm.repository;

import com.example.asm.model.Role;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

@Repository
public interface RoleRepo extends JpaRepository<Role, Integer> {

    // Lấy danh sách Role chưa xóa (status = 1)
    @Query(value = "SELECT * FROM Role WHERE status = ?1",
            countQuery = "SELECT count(*) FROM Role WHERE status = ?1",
            nativeQuery = true)
    Page<Role> findByStatus(Integer status, Pageable pageable);

    // Tìm kiếm theo tên + phân trang
    @Query(value = "SELECT * FROM Role WHERE name LIKE %?1% AND status = 1",
            countQuery = "SELECT count(*) FROM Role WHERE name LIKE %?1% AND status = 1",
            nativeQuery = true)
    Page<Role> searchByName(String name, Pageable pageable);

    // Tìm kiếm theo khoảng Reservation + phân trang
    @Query(value = "SELECT * FROM Role WHERE maxReservationLimit BETWEEN ?1 AND ?2 AND status = 1",
            countQuery = "SELECT count(*) FROM Role WHERE maxReservationLimit BETWEEN ?1 AND ?2 AND status = 1",
            nativeQuery = true)
    Page<Role> searchByMaxReservation(Integer limit1, Integer limit2, Pageable pageable);
}