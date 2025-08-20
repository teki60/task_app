package com.example.task.taskApp.model.request;

import com.example.task.taskApp.model.enums.Priority;
import com.example.task.taskApp.model.enums.Status;
import jakarta.persistence.Column;
import lombok.*;

import java.time.LocalDateTime;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class TaskRequest {
    @Column(nullable = false)
    private String taskTitle;

    private String taskDescription;

    private LocalDateTime taskStartDate;

    private LocalDateTime taskEndDate;

    @Column(nullable = false)
    private Status taskStatus;

    @Column(nullable = false)
    private Priority taskPriority;
}
