package com.todoapp.repository;

import com.todoapp.entity.Todo;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import java.util.List;

public interface TodoRepository extends JpaRepository<Todo, Long> {

    @Query(value = "SELECT * FROM todos WHERE completed = false AND due_date < CURDATE()", nativeQuery = true)
List<Todo> findByOverDueDate();



    /* By extending JpaRepository, Spring automatically provides common methods, such as:
        findAll() → Get all rows from the todo table
        save(entity) → Insert or update an entity
        deleteById(id) → Delete an entity by id
        findById(id) → Find an entity by id
       You don’t have to write findAll() yourself; it’s already inherited from JpaRepository.
    */

    // built-in current date in SQL: CURDATE()
}
