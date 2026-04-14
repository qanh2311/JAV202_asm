package com.example.asm.repository;

import com.example.asm.model.LoanDetail;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

@Repository
public interface LoanDetailRepo extends JpaRepository<LoanDetail, Integer> {

    // 1. Tìm theo Tên Sách (Search by Book Title)
    @Query("SELECT ld FROM LoanDetail ld WHERE ld.book.title LIKE %?1%")
    Page<LoanDetail> findByBookTitle(String title, Pageable pageable);

    // 2. Tìm theo Khoảng Số lượng mượn (Search by Quantity)
    @Query("SELECT ld FROM LoanDetail ld WHERE ld.quantity >= ?1 AND ld.quantity <= ?2")
    Page<LoanDetail> findByQuantityRange(Integer min, Integer max, Pageable pageable);
}