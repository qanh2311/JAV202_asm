package com.example.asm.repository;

import com.example.asm.model.BookCategory;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

@Repository
public interface BookCategoryRepo extends JpaRepository<BookCategory, Integer> {

    // 1. Tìm kiếm theo Tên Thể Loại (Category Name)
    @Query("SELECT bc FROM BookCategory bc WHERE bc.category.name LIKE %?1%")
    Page<BookCategory> findByCategoryName(String cateName, Pageable pageable);

    // 2. Tìm kiếm theo Khoảng Số Lượng Sách Sẵn Có (availableCopies)
    @Query("SELECT bc FROM BookCategory bc WHERE bc.book.availableCopies >= ?1 AND bc.book.availableCopies <= ?2")
    Page<BookCategory> findByBookQty(Integer min, Integer max, Pageable pageable);
}