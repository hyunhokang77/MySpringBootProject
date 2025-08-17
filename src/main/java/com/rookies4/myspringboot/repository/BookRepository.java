package com.rookies4.myspringboot.repository;

import com.rookies4.myspringboot.entity.BookEntity;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

public interface BookRepository extends JpaRepository<BookEntity, Long> {

    // ISBN은 유니크이므로 Optional로 조회
    Optional<BookEntity> findByIsbn(String isbn);

    // 저자는 여러 권이 나올 수 있으므로 List로 조회
    List<BookEntity> findByAuthor(String author);
}
