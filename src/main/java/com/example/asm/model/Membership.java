package com.example.asm.model;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Entity
@Table(name = "Membership")
public class Membership {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    @Column(name = "startDate")
    private java.time.LocalDate startDate;

    @Column(name = "endDate")
    private java.time.LocalDate endDate;

    @Column(name = "status")
    private String status;

    @Column(name = "maxLoanBooks")
    private Integer maxLoanBooks;

    @Column(name = "maxReservationBooks")
    private Integer maxReservationBooks;

    @Column(name = "statusdelete")
    private Integer statusdelete = 1;
}
