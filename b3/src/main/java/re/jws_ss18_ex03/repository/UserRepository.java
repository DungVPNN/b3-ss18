package re.jws_ss18_ex03.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import re.jws_ss18_ex03.entity.User;
import java.util.Optional;

public interface UserRepository extends JpaRepository<User, Long> {
    Optional<User> findByEmail(String email);
    boolean existsByEmail(String email);
}
