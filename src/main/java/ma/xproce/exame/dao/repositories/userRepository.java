package ma.xproce.exame.dao.repositories;

import ma.xproce.exame.dao.entities.User;
import org.springframework.data.jpa.repository.JpaRepository;


public interface userRepository extends JpaRepository<User, Long> {
    public User findByUsername(String username);

}
