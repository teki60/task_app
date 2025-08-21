package com.example.task.taskApp.controller;


import com.example.task.taskApp.entity.Task;
import com.example.task.taskApp.exceptions.TaskNotFoundException;
import com.example.task.taskApp.model.enums.Priority;
import com.example.task.taskApp.model.enums.SortType;
import com.example.task.taskApp.model.enums.Status;
import com.example.task.taskApp.model.request.TaskDateRange;
import com.example.task.taskApp.model.request.TaskRequest;
import com.example.task.taskApp.model.response.TaskResponse;
import com.example.task.taskApp.service.TaskService;
import com.fasterxml.jackson.core.JsonProcessingException;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("api/v1/task")
@RequiredArgsConstructor
public class TaskController {

    private final TaskService taskService;

    @PostMapping("create")
    public TaskResponse createTask(@RequestBody TaskRequest taskRequest) throws JsonProcessingException {
        return taskService.createTask(taskRequest);
    }

    @PostMapping("create-multiple")
    public List<TaskResponse> createMultipleTasks(@RequestBody List<Task> tasks) {
        return taskService.createMultipleTasks(tasks);
    }

    @PutMapping("update/{id}")
    public TaskResponse updateTask(@RequestBody TaskRequest taskRequest, @PathVariable Long id) throws TaskNotFoundException, JsonProcessingException {
        return taskService.updateTask(id, taskRequest);
    }

    @GetMapping("tasks")
    public List<TaskResponse> getAllTasks() {
        return taskService.getAllTasks();
    }

    @GetMapping("tasks/{id}")
    public TaskResponse getTask(@PathVariable Long id) throws TaskNotFoundException {
        //TODO:should throw an exception if task does not exist
        return taskService.getTask(id);
    }

    @GetMapping("status")
    public List<TaskResponse> findAllByTaskStatusIn(@RequestParam List<Status> statusList) {
        return taskService.findAllByTaskStatusIn(statusList);
    }

    @GetMapping("priority")
    public List<TaskResponse> findAllByTaskPriorityIn(@RequestParam List<Priority> priorityList) {
        return taskService.findAllByTaskPriorityIn(priorityList);
    }

    @GetMapping("keyword")
    public List<TaskResponse> findAllByKeyword(@RequestParam String keyword) {
        return taskService.findAllByKeyword(keyword);
    }

    @GetMapping("start-date")
    public List<TaskResponse> findAllByOrderByTaskStartDate(@RequestParam SortType sort) {
        return taskService.findAllByOrderByTaskStartDate(sort);
    }

    @GetMapping("start-date-between")
    public List<TaskResponse> findAllByTaskStartDateBetween(@RequestBody TaskDateRange taskDateRange) {
        return taskService.findAllByTaskStartDateBetween(taskDateRange);
    }

    @GetMapping("end-before")
    public List<TaskResponse> findAllByTaskEndDateBetween(@RequestParam int days) {
        return taskService.findAllByTaskEndDateBetween(days);
    }

    @GetMapping("remaining-days")
    public List<TaskResponse> findAllByRemainingDays() {
        return taskService.findAllByRemainingDays();
    }
}
