package com.example.task.taskApp.model.response;

import com.example.task.taskApp.model.enums.Priority;
import com.example.task.taskApp.model.enums.Status;
import jakarta.persistence.Column;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class TaskResponse {

    private String taskTitle;

    private String taskDescription;

    private LocalDateTime taskStartDate;

    private LocalDateTime taskEndDate;

    private Status taskStatus;

    private Priority taskPriority;

    private LocalDateTime taskCreatedOn;

    private LocalDateTime taskUpdatedOn;

    private Long taskRemainingDays;
}
