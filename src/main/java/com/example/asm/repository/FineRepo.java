package com.example.asm.repository;

import com.example.asm.model.Fine;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

@Repository
public interface FineRepo extends JpaRepository<Fine, Integer> {

    // 1. Show danh sách: Chỉ lấy những thằng chưa ẩn
    @Query(value = "SELECT * FROM Fine WHERE statusdelete = 1",
            countQuery = "SELECT count(*) FROM Fine WHERE statusdelete = 1",
            nativeQuery = true)
    Page<Fine> findAllActive(Pageable pageable);

    // 2. Lọc theo Status (Paid/Unpaid) + Chỉ lấy thằng chưa ẩn
    @Query(value = "SELECT * FROM Fine WHERE status = ?1 AND statusdelete = 1",
            countQuery = "SELECT count(*) FROM Fine WHERE status = ?1 AND statusdelete = 1",
            nativeQuery = true)
    Page<Fine> searchByStatus(String status, Pageable pageable);

    // 3. Lọc theo khoảng Hạn nộp (Min-Max) + Chỉ lấy thằng chưa ẩn
    @Query(value = "SELECT * FROM Fine WHERE dueDate BETWEEN ?1 AND ?2 AND statusdelete = 1",
            countQuery = "SELECT count(*) FROM Fine WHERE dueDate BETWEEN ?1 AND ?2 AND statusdelete = 1",
            nativeQuery = true)
    Page<Fine> searchByDueDateRange(String start, String end, Pageable pageable);
}