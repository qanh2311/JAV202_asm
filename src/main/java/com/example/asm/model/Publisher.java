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
@Table(name = "Publisher")
public class Publisher {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    @Column(name = "name")
    private String name;

    @Column(name = "totalPublishedBooks")
    private Integer totalPublishedBooks;

    @Column(name = "averageLoanDays")
    private Double averageLoanDays;

    @Column(name = "status")
    private Integer status = 1;
}
