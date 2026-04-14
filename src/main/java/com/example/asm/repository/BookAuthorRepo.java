package com.example.asm.repository;

import com.example.asm.model.BookAuthor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

@Repository
public interface BookAuthorRepo extends JpaRepository<BookAuthor, Integer> {

    // 1. Tìm kiếm theo Tên Tác Giả
    @Query("SELECT ba FROM BookAuthor ba WHERE ba.author.name LIKE %?1%")
    Page<BookAuthor> findByAuthorName(String authorName, Pageable pageable);

    // 2. Tìm kiếm theo Khoảng Số Lượng Sách Sẵn Có (availableCopies lấy từ bảng Book)
    @Query("SELECT ba FROM BookAuthor ba WHERE ba.book.availableCopies >= ?1 AND ba.book.availableCopies <= ?2")
    Page<BookAuthor> findByBookQty(Integer min, Integer max, Pageable pageable);
}