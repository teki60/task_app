package com.example.task.taskApp.model.request;

import com.example.task.taskApp.model.enums.Action;
import com.fasterxml.jackson.annotation.JsonFormat;
import jakarta.persistence.Column;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import lombok.*;
import org.springframework.stereotype.Component;
import org.w3c.dom.Text;

import java.time.LocalDateTime;



@Data
@Component
@AllArgsConstructor
@NoArgsConstructor
public class TaskHistoryRequest {

    private Long taskID;

    @Enumerated(EnumType.STRING)
    private Action taskAction;

    @Column(columnDefinition = "TEXT")
    private String taskOldValue;

    @Column(columnDefinition = "TEXT")
    private String taskNewValue;
}
