package com.example.task.taskApp.repository;

import com.example.task.taskApp.entity.Task;
import com.example.task.taskApp.model.enums.Priority;
import com.example.task.taskApp.model.enums.SortType;
import com.example.task.taskApp.model.enums.Status;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import java.time.LocalDateTime;
import java.util.List;

public interface TaskRepository extends JpaRepository<Task,Long> {

    List<Task> findAllByTaskPriorityIn(List<Priority> priorityList);

    @Query("select t from Task t where t.taskTitle like concat('%',:keyword,'%') or t.taskDescription like concat('%',:keyword,'%')")
    List<Task> findAllByKeyword(String keyword);

    List<Task> findAllByTaskStatusIn(List<Status> statusList);

    List<Task> findAllByTaskStartDateBetween(LocalDateTime fromDate, LocalDateTime toDate);

    List<Task> findAllByTaskEndDateBetween(LocalDateTime fromDate, LocalDateTime toDate);

    List<Task> findAllByOrderByTaskStartDateAsc();

    List<Task> findAllByOrderByTaskStartDateDesc();
}

