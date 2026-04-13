package com.example.asm.model;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import org.springframework.format.annotation.DateTimeFormat; // Nhớ import dòng này

import java.math.BigDecimal;
import java.util.Date;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Entity
@Table(name = "Loan")
public class Loan {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id")
    private Integer id;

    // 1. Thêm Format cho Ngày Mượn
    @DateTimeFormat(pattern = "yyyy-MM-dd")
    @Column(name = "loanDate")
    private Date loanDate;

    // 2. Thêm Format cho Hạn Trả
    @DateTimeFormat(pattern = "yyyy-MM-dd")
    @Column(name = "dueDate")
    private Date dueDate;

    // 3. Thêm Format cho Ngày Trả Thực Tế
    @DateTimeFormat(pattern = "yyyy-MM-dd")
    @Column(name = "returnDate")
    private Date returnDate;

    @Column(name = "status")
    private String status;

    @Column(name = "totalBooks")
    private Integer totalBooks;

    @Column(name = "overdueDays")
    private Integer overdueDays;

    @Column(name = "fineAmount")
    private BigDecimal fineAmount;

    @Column(name = "reminderSent")
    private Boolean reminderSent;

    @ManyToOne(fetch = FetchType.EAGER)
    @JoinColumn(name = "user_id", referencedColumnName = "id")
    private User user;

    @Column(name = "statusdelete")
    private Integer statusdelete = 1;
}