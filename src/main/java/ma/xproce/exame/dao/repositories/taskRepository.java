package ma.xproce.exame.dao.repositories;

import ma.xproce.exame.dao.entities.Task;
import org.springframework.data.jpa.repository.JpaRepository;

public interface taskRepository extends JpaRepository<Task, Long> {
    Task save(Task task);
}
