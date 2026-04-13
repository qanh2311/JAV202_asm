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
@Table(name = "Book")
public class Book {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    @Column(name = "title")
    private String title;

    @Column(name = "ISBN")
    private String isbn;

    @Column(name = "language")
    private String language;

    @Column(name = "edition")
    private String edition;

    @Column(name = "totalCopies")
    private Integer totalCopies;

    @Column(name = "availableCopies")
    private Integer availableCopies;

    @Column(name = "minLoanDays")
    private Integer minLoanDays;

    @Column(name = "maxLoanDays")
    private Integer maxLoanDays;

    @Column(name = "popularityScore")
    private Integer popularityScore;

    @ManyToOne(fetch = FetchType.EAGER)
    @JoinColumn(name = "publisher_id", referencedColumnName = "id")
    private Publisher publisher;

    @ManyToOne(fetch = FetchType.EAGER)
    @JoinColumn(name = "category_id", referencedColumnName = "id")
    private Category category;

    @Column(name = "statusdelete")
    private Integer statusdelete = 1;
}
