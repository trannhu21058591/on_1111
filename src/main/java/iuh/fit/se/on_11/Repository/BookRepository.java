package iuh.fit.se.on_11.Repository;

import iuh.fit.se.on_11.entity.Book;
import org.springframework.data.jpa.repository.JpaRepository;

public interface BookRepository extends JpaRepository<Book, Long> {
}
