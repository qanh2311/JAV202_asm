package com.example.asm.repository;

import com.example.asm.model.User;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

@Repository
public interface UserRepo extends JpaRepository<User, Integer> {

    // 1. Hiển thị danh sách chưa xóa
    @Query(value = "SELECT * FROM [User] WHERE statusdelete = ?1",
            countQuery = "SELECT count(*) FROM [User] WHERE statusdelete = ?1",
            nativeQuery = true)
    Page<User> findByStatusdelete(Integer statusdelete, Pageable pageable);

    // 2. Tìm kiếm theo Tên
    @Query(value = "SELECT * FROM [User] WHERE name LIKE %?1% AND statusdelete = 1",
            countQuery = "SELECT count(*) FROM [User] WHERE name LIKE %?1% AND statusdelete = 1",
            nativeQuery = true)
    Page<User> searchByName(String name, Pageable pageable);

    // 3. Tìm kiếm theo Membership (Hạng thành viên)
    // Sửa tìm kiếm theo Membership thành tìm theo khoảng Reservation Limit
    @Query(value = "SELECT * FROM [User] WHERE reservationLimit BETWEEN ?1 AND ?2 AND statusdelete = 1",
            countQuery = "SELECT count(*) FROM [User] WHERE reservationLimit BETWEEN ?1 AND ?2 AND statusdelete = 1",
            nativeQuery = true)
    Page<User> searchByReservationLimitRange(Integer min, Integer max, Pageable pageable);
}