package saas.actionalert.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import saas.actionalert.domain.User;

import java.util.Optional;

public interface UserRepository extends JpaRepository<User, Long> {

    Optional<User> findByEmail(String email);
}
