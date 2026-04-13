package com.example.asm.repository;

import com.example.asm.model.Loan;
import org.springframework.data.domain.*;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

@Repository
public interface LoanRepo extends JpaRepository<Loan, Integer> {

    @Query(value = "SELECT * FROM Loan WHERE statusdelete = 1",
            countQuery = "SELECT count(*) FROM Loan WHERE statusdelete = 1",
            nativeQuery = true)
    Page<Loan> findAllActive(Pageable pageable);

    @Query(value = "SELECT * FROM Loan WHERE status = ?1 AND statusdelete = 1", nativeQuery = true)
    Page<Loan> searchByStatus(String status, Pageable pageable);

    @Query(value = "SELECT * FROM Loan WHERE loanDate BETWEEN ?1 AND ?2 AND statusdelete = 1", nativeQuery = true)
    Page<Loan> searchByLoanDate(String start, String end, Pageable pageable);
}