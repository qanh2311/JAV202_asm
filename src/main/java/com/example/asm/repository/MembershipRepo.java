package com.example.asm.repository;

import com.example.asm.model.Membership;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

@Repository
public interface MembershipRepo extends JpaRepository<Membership, Integer> {

    // Hiển thị danh sách chưa bị xóa mềm [cite: 149]
    @Query(value = "SELECT * FROM Membership WHERE statusdelete = 1",
            countQuery = "SELECT count(*) FROM Membership WHERE statusdelete = 1",
            nativeQuery = true)
    Page<Membership> findAllActive(Pageable pageable);

    // Tìm kiếm loại 1: Theo status nghiệp vụ (Active/Inactive) [cite: 145]
    @Query(value = "SELECT * FROM Membership WHERE status = ?1 AND statusdelete = 1",
            countQuery = "SELECT count(*) FROM Membership WHERE status = ?1 AND statusdelete = 1",
            nativeQuery = true)
    Page<Membership> searchByStatus(String status, Pageable pageable);

    // Tìm kiếm loại 2: Theo khoảng Max Loan Books [cite: 147]
    @Query(value = "SELECT * FROM Membership WHERE maxLoanBooks BETWEEN ?1 AND ?2 AND statusdelete = 1",
            countQuery = "SELECT count(*) FROM Membership WHERE maxLoanBooks BETWEEN ?1 AND ?2 AND statusdelete = 1",
            nativeQuery = true)
    Page<Membership> searchByMaxLoanRange(Integer min, Integer max, Pageable pageable);
}