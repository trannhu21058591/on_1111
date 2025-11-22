package iuh.fit.se.on_11.Repository;

import iuh.fit.se.on_11.entity.Authors;
import org.springframework.data.jpa.repository.JpaRepository;

public interface AuthorRepository extends JpaRepository<Authors, Long> {
}
