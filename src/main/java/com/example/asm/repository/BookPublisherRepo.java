package com.example.asm.repository;

import com.example.asm.model.BookPublisher;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

@Repository
public interface BookPublisherRepo extends JpaRepository<BookPublisher, Integer> {

    // 1. Tìm theo tên sách (Like query)
    @Query("SELECT bp FROM BookPublisher bp WHERE bp.book.title LIKE %?1%")
    Page<BookPublisher> findByBookTitle(String title, Pageable pageable);

    // 2. Tìm theo khoảng ID (Min-Max) - Cái này để sếp demo lọc số cực chuẩn
    @Query("SELECT bp FROM BookPublisher bp WHERE bp.id BETWEEN ?1 AND ?2")
    Page<BookPublisher> findByIdRange(Integer min, Integer max, Pageable pageable);
}