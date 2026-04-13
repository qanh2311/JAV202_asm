package com.example.asm.repository;

import com.example.asm.model.Category;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

@Repository
public interface CategoryRepo extends JpaRepository<Category, Integer> {

    // 1. Lấy danh sách mặc định (Chỉ lấy những thằng status = 1)
    @Query(value = "SELECT * FROM Category WHERE status = 1",
            countQuery = "SELECT count(*) FROM Category WHERE status = 1",
            nativeQuery = true)
    Page<Category> findAllActive(Pageable pageable);

    // 2. Tìm kiếm theo Tên (Kèm điều kiện status = 1)
    @Query(value = "SELECT * FROM Category WHERE name LIKE %?1% AND status = 1",
            countQuery = "SELECT count(*) FROM Category WHERE name LIKE %?1% AND status = 1",
            nativeQuery = true)
    Page<Category> searchByName(String name, Pageable pageable);

    // 3. Tìm kiếm theo khoảng Tổng số sách (Min - Max) và status = 1
    @Query(value = "SELECT * FROM Category WHERE (totalBooks BETWEEN ?1 AND ?2) AND status = 1",
            countQuery = "SELECT count(*) FROM Category WHERE (totalBooks BETWEEN ?1 AND ?2) AND status = 1",
            nativeQuery = true)
    Page<Category> searchByTotalBooks(Integer min, Integer max, Pageable pageable);
}