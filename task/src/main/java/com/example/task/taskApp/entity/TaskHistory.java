package com.example.task.taskApp.entity;

import com.example.task.taskApp.model.enums.Action;
import com.fasterxml.jackson.annotation.JsonFormat;
import jakarta.persistence.*;
import lombok.*;
import org.w3c.dom.Text;

import java.time.LocalDateTime;

@Data
@Entity
@Table(name = "task_history")
public class TaskHistory {
    @Id
    @SequenceGenerator(name = "taskHistory_sequence", sequenceName = "taskHistory_sequence", allocationSize = 1)
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private Long taskId;

    @Enumerated(EnumType.STRING)
    private Action taskAction;

    @Lob
    @Column(columnDefinition = "TEXT")
    private String taskOldValue;

    @Lob
    @Column(columnDefinition = "TEXT")
    private String taskNewValue;
}
