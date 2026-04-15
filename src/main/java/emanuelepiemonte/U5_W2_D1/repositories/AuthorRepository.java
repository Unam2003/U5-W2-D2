package emanuelepiemonte.U5_W2_D1.repositories;

import emanuelepiemonte.U5_W2_D1.entities.Author;
import org.springframework.data.jpa.repository.JpaRepository;

public interface AuthorRepository extends JpaRepository<Author, Long> {
    boolean existsByEmail(String email);
}
