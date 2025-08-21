package com.example.task.taskApp.model.response;

import com.example.task.taskApp.model.enums.Action;
import jakarta.persistence.*;
import lombok.*;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class TaskHistoryResponse {

    private Long taskId;

    @Enumerated(EnumType.STRING)
    private Action taskAction;

    @Column(columnDefinition = "TEXT")
    private String taskOldValue;

    @Column(columnDefinition = "TEXT")
    private String taskNewValue;

}
