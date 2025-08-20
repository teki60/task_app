package com.example.task.taskApp.model.request;

import lombok.Data;

import java.time.LocalDateTime;

@Data
public class TaskDateRange {
    private LocalDateTime taskFromDate;
    private LocalDateTime taskToDate;
}
