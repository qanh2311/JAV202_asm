package com.example.asm.repository;
import com.example.asm.model.Book;
import org.springframework.data.domain.*;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

public interface BookRepo extends JpaRepository<Book, Integer> {
    @Query(value = "SELECT * FROM Book WHERE statusdelete = 1", nativeQuery = true)
    Page<Book> findAllActive(Pageable pageable);

    @Query(value = "SELECT * FROM Book WHERE statusdelete = 1 " +
            "AND (?1 = '' OR title LIKE %?1% OR ISBN LIKE %?1%) " +
            "AND (?2 IS NULL OR minLoanDays >= ?2) " +
            "AND (?3 IS NULL OR maxLoanDays <= ?3)", nativeQuery = true)
    Page<Book> searchAdvanced(String title, Integer min, Integer max, Pageable pageable);
}