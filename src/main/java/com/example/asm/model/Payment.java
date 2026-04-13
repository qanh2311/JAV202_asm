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
@Table(name = "Payment")
public class Payment {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id")
    private Integer id;

    @Column(name = "amount")
    private BigDecimal amount;

    @Column(name = "paymentDate")
    @DateTimeFormat(pattern = "yyyy-MM-dd")
    private Date paymentDate;

    @Column(name = "method")
    private String method; // Cash / Card / Online

    @Column(name = "receiptNumber")
    private String receiptNumber;

    @Column(name = "status")
    private String status; // Completed / Pending / Failed

    @ManyToOne(fetch = FetchType.EAGER)
    @JoinColumn(name = "fine_id", referencedColumnName = "id")
    private Fine fine;
}