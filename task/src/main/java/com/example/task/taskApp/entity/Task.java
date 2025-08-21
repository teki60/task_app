package com.example.task.taskApp.entity;


import com.example.task.taskApp.model.enums.*;
import com.fasterxml.jackson.annotation.JsonFormat;
import jakarta.persistence.*;
import lombok.*;
import org.springframework.data.annotation.CreatedDate;
import org.springframework.data.annotation.LastModifiedDate;

import java.time.LocalDateTime;

@Data
@Entity
@Table
public class Task {

    @Id
//    @SequenceGenerator(name = "task_seq",sequenceName = "task_sequence",allocationSize = 1)
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private String taskTitle;

    private String taskDescription;

    @JsonFormat(shape = JsonFormat.Shape.STRING, pattern = "yyyy-MM-dd'T'HH:mm:ss")
    @CreatedDate
    private LocalDateTime taskCreatedOn;

    @JsonFormat(shape = JsonFormat.Shape.STRING, pattern = "yyyy-MM-dd'T'HH:mm:ss")
    @LastModifiedDate
    private LocalDateTime taskUpdatedOn;

    @JsonFormat(shape = JsonFormat.Shape.STRING, pattern = "yyyy-MM-dd'T'HH:mm:ss")
    @Column(name = "task_start_date")
    private LocalDateTime taskStartDate;

    @JsonFormat(shape = JsonFormat.Shape.STRING, pattern = "yyyy-MM-dd'T'HH:mm:ss")
    @Column(name = "task_end_date")
    private LocalDateTime taskEndDate;

    @Column(nullable = false)
    @Enumerated(EnumType.STRING)
    private Status taskStatus;

    @Column(nullable = false)
    @Enumerated(EnumType.STRING)
    private Priority taskPriority;

    @PrePersist
    protected void onCreate(){
        taskCreatedOn = LocalDateTime.now();
        taskUpdatedOn = LocalDateTime.now();
    }

    @PreUpdate
    protected void onUpdate(){
        taskUpdatedOn = LocalDateTime.now();
    }

    public static Task clone(Task task){
        Task copy = new Task();
        copy.setId(task.id);
        copy.setTaskTitle(task.taskTitle);
        copy.setTaskDescription(task.taskDescription);
        copy.setTaskStatus(task.taskStatus);
        copy.setTaskPriority(task.taskPriority);
        copy.setTaskStartDate(task.taskStartDate);
        copy.setTaskEndDate(task.taskEndDate);
        copy.setTaskCreatedOn(task.taskCreatedOn);
        copy.setTaskUpdatedOn(task.taskUpdatedOn);
        return copy;
    }

}


