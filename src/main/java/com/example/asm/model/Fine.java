package com.example.asm.model;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import org.springframework.format.annotation.DateTimeFormat;

import java.math.BigDecimal;
import java.util.Date;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Entity
@Table(name = "Fine")
public class Fine {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id")
    private Integer id;

    @Column(name = "amount")
    private BigDecimal amount;

    @Column(name = "reason")
    private String reason; // Trễ hạn / Mất sách

    @Column(name = "issuedDate")
    @DateTimeFormat(pattern = "yyyy-MM-dd") // Thêm dòng này
    private Date issuedDate;

    @Column(name = "dueDate")
    @DateTimeFormat(pattern = "yyyy-MM-dd") // Thêm dòng này
    private Date dueDate;

    @Column(name = "status")
    private String status; // Unpaid / Paid [cite: 165]

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "loan_id", referencedColumnName = "id")
    private Loan loan;

    @Column(name = "statusdelete")
    private Integer statusdelete = 1;
}