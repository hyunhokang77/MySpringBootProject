package com.rookies4.myspringboot.repository;

import com.rookies4.myspringboot.entity.BookEntity;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.context.ActiveProfiles;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

import static org.assertj.core.api.Assertions.assertThat;

@SpringBootTest
@ActiveProfiles("test")
class BookRepositoryTest {

    @Autowired
    BookRepository bookRepository;

    @Test
    @DisplayName("도서 등록 테스트")
    @Transactional
    void testCreateBook() {
        // Given
        BookEntity book = BookEntity.builder()
                .title("스프링 부트 입문")
                .author("홍길동")
                .isbn("9788956746425")
                .price(30000)
                .publishDate(LocalDate.of(2025, 5, 7))
                .build();

        // When
        BookEntity saved = bookRepository.save(book);

        // Then
        assertThat(saved.getId()).isNotNull();
        assertThat(saved.getIsbn()).isEqualTo("9788956746425");
        assertThat(saved.getTitle()).isEqualTo("스프링 부트 입문");
    }

    @Test
    @DisplayName("ISBN으로 도서 조회 테스트")
    @Transactional
    void testFindByIsbn() {
        // Given
        BookEntity book = BookEntity.builder()
                .title("JPA 프로그래밍")
                .author("박둘리")
                .isbn("9788956746432")
                .price(35000)
                .publishDate(LocalDate.of(2025, 4, 30))
                .build();
        bookRepository.save(book);

        // When
        Optional<BookEntity> found = bookRepository.findByIsbn("9788956746432");

        // Then
        assertThat(found).isPresent();
        assertThat(found.get().getTitle()).isEqualTo("JPA 프로그래밍");
        assertThat(found.get().getAuthor()).isEqualTo("박둘리");
    }

    @Test
    @DisplayName("저자명으로 도서 목록 조회 테스트")
    @Transactional
    void testFindByAuthor() {
        // Given: 동일 저자 2권 저장 (ISBN은 서로 다르게)
        BookEntity b1 = BookEntity.builder()
                .title("스프링 부트 입문")
                .author("홍길동")
                .isbn("9788956746426")
                .price(30000)
                .publishDate(LocalDate.of(2025, 5, 7))
                .build();
        BookEntity b2 = BookEntity.builder()
                .title("스프링 부트 실전")
                .author("홍길동")
                .isbn("9788956746427")
                .price(34000)
                .publishDate(LocalDate.of(2025, 6, 1))
                .build();
        bookRepository.save(b1);
        bookRepository.save(b2);

        // When
        List<BookEntity> booksByAuthor = bookRepository.findByAuthor("홍길동");

        // Then
        assertThat(booksByAuthor).hasSizeGreaterThanOrEqualTo(2);
        assertThat(booksByAuthor).extracting(BookEntity::getAuthor).containsOnly("홍길동");
    }

    @Test
    @DisplayName("도서 정보 수정 테스트")
    @Transactional
    void testUpdateBook() {
        // Given
        BookEntity book = BookEntity.builder()
                .title("JPA 프로그래밍")
                .author("박둘리")
                .isbn("9788956746433")
                .price(35000)
                .publishDate(LocalDate.of(2025, 4, 30))
                .build();
        BookEntity saved = bookRepository.save(book);

        // When: 일부 필드 변경
        saved.setPrice(36000);
        saved.setTitle("JPA 프로그래밍(개정판)");
        BookEntity updated = bookRepository.save(saved);

        // Then
        assertThat(updated.getPrice()).isEqualTo(36000);
        assertThat(updated.getTitle()).contains("개정판");
    }

    @Test
    @DisplayName("도서 삭제 테스트")
    @Transactional
    void testDeleteBook() {
        // Given
        BookEntity book = BookEntity.builder()
                .title("삭제용 도서")
                .author("삭제저자")
                .isbn("9788956746999")
                .price(10000)
                .publishDate(LocalDate.of(2025, 1, 1))
                .build();
        BookEntity saved = bookRepository.save(book);
        Long id = saved.getId();

        // When
        bookRepository.deleteById(id);

        // Then
        Optional<BookEntity> afterDelete = bookRepository.findById(id);
        assertThat(afterDelete).isNotPresent();
    }
}
