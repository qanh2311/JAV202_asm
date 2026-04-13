package com.example.asm.model;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import java.math.BigDecimal;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Entity
@Table(name = "[User]")
public class User {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    @Column(name = "name")
    private String name;

    @Column(name = "email", unique = true)
    private String email;

    @Column(name = "status")
    private String status;

    @Column(name = "membershipLevel")
    private String membershipLevel;

    // --- BẮT ĐẦU PHẦN MÀY ĐANG THIẾU ---
    @Column(name = "maxLoanLimit")
    private Integer maxLoanLimit;

    @Column(name = "currentLoanCount")
    private Integer currentLoanCount = 0;

    @Column(name = "overdueCount")
    private Integer overdueCount = 0;

    @Column(name = "reservationLimit")
    private Integer reservationLimit;
    // --- KẾT THÚC PHẦN THIẾU ---

    @Column(name = "penaltyBalance")
    private BigDecimal penaltyBalance;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "role_id", referencedColumnName = "id")
    private Role role;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "membership_id", referencedColumnName = "id")
    private Membership membership;

    @Column(name = "statusdelete")
    private Integer statusdelete = 1;
}