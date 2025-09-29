package com.example.prueba_sara;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import java.util.List;

//acceso a la base de datos
public interface TaskRepository extends JpaRepository<Task, Long> {

    @Query("""
           select t from Task t
           where (:status = 'all')
              or (:status = 'pending' and t.done = false)
              or (:status = 'done' and t.done = true)
           """)
    List<Task> findByStatus(String status);
}