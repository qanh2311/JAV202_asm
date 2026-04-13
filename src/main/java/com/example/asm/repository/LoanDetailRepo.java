package com.example.asm.repository;

import com.example.asm.model.LoanDetail;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface LoanDetailRepo extends JpaRepository<LoanDetail, Integer> {
}