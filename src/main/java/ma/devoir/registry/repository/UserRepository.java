package ma.devoir.registry.repository;

import ma.devoir.registry.domain.User;
import org.springframework.data.jpa.repository.JpaRepository;

/** Spring génère le SQL à partir du nom des méthodes. */
public interface UserRepository extends JpaRepository<User, String> {
    boolean existsByEmail(String email);
}