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
    @SequenceGenerator(name="taskHistory_sequence", sequenceName = "taskHistory_sequence", allocationSize = 1)
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private Long taskID;

    @Enumerated(EnumType.STRING)
    private Action taskAction;

    @JsonFormat(shape = JsonFormat.Shape.STRING, pattern = "yyyy-MM-dd'T'HH:mm:ss")
    private LocalDateTime timestamp;

//    private Text taskOldValue;
    @Lob
@Column(columnDefinition = "TEXT")
    private String taskOldValue;
//    private Text taskNewValue;
    @Lob
    @Column(columnDefinition = "TEXT")
    private String taskNewValue;
}
