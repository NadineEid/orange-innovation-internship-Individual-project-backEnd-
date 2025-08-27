package org.example.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;
import org.example.model.Task;

public interface TaskRepository extends JpaRepository<Task, Long> {

    // استرجاع التاسكات حسب الـ status (Enum)
    List<Task> findByStatus(Task.Status status);
}
