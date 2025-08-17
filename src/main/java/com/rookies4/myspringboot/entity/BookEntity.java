package com.rookies4.myspringboot.entity;

import jakarta.persistence.*;
import lombok.*;
import java.time.LocalDate;

@Entity
@Table(
    name = "books",
    uniqueConstraints = @UniqueConstraint(name = "uk_books_isbn", columnNames = "isbn")
)
@Getter @Setter
@NoArgsConstructor @AllArgsConstructor @Builder
public class BookEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)  private String title;
    @Column(nullable = false)  private String author;

    @Column(nullable = false, length = 20) // 하이픈 포함 여유
    private String isbn;

    @Column(nullable = false)
    private LocalDate publishDate;

    @Column(nullable = false)
    private Integer price;
}
