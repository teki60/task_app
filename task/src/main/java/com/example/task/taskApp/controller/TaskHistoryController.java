package com.example.task.taskApp.controller;

import com.example.task.taskApp.model.response.TaskHistoryResponse;
import com.example.task.taskApp.service.TaskHistoryService;
import lombok.*;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequiredArgsConstructor
@RequestMapping("api/v1/task")
public class TaskHistoryController {

    private final TaskHistoryService taskHistoryService;

    @GetMapping("history/{taskId}")
    public List<TaskHistoryResponse> getHistoryBYId(@PathVariable Long taskId){
        return taskHistoryService.getHistoryById(taskId);
    }


}
