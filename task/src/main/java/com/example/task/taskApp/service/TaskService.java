package com.example.task.taskApp.service;

import com.example.task.taskApp.entity.Task;
import com.example.task.taskApp.entity.TaskHistory;
import com.example.task.taskApp.exceptions.TaskNotFoundException;
import com.example.task.taskApp.helper.TaskHelper;
import com.example.task.taskApp.mapper.TaskResponseMapper;
import com.example.task.taskApp.model.enums.Action;
import com.example.task.taskApp.model.enums.Priority;
import com.example.task.taskApp.model.enums.SortType;
import com.example.task.taskApp.model.enums.Status;
import com.example.task.taskApp.model.request.TaskDateRange;
import com.example.task.taskApp.model.request.TaskRequest;
import com.example.task.taskApp.model.response.TaskResponse;
import com.example.task.taskApp.repository.TaskHistoryRepository;
import com.example.task.taskApp.repository.TaskRepository;
import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.time.temporal.ChronoUnit;
import java.util.ArrayList;
import java.util.List;


@Service
@RequiredArgsConstructor
public class TaskService {

    private final TaskResponseMapper taskResponseMapper;

    private final TaskHistoryRepository taskHistoryRepository;

    private final TaskRepository taskRepository;

    private final ObjectMapper objectMapper;

    public TaskResponse createTask(TaskRequest taskRequest) throws JsonProcessingException {
        Task task = TaskHelper.fromTaskRequest(taskRequest);
        taskRepository.save(task);
        addTaskHistory(task.getId(), Action.CREATED, null, task);

        return TaskHelper.fromTask(task);
    }

    public TaskResponse updateTask(Long id, TaskRequest taskRequest) throws TaskNotFoundException, JsonProcessingException {

        Task oldTask = taskRepository.findById(id).orElseThrow(() -> new TaskNotFoundException("Task with id " + id + " not found"));
        Task newTask = objectMapper.readValue(objectMapper.writeValueAsString(oldTask), Task.class);
        taskResponseMapper.updateTaskFromRequest(taskRequest, newTask);
        taskRepository.save(newTask);
        addTaskHistory(id, Action.UPDATED, oldTask, newTask);

        return TaskHelper.fromTask(newTask);

    }

    public void addTaskHistory(Long id, Action action, Task oldTask, Task newTask) throws JsonProcessingException {
        TaskHistory taskHistory = new TaskHistory();

        taskHistory.setTaskAction(action);
        taskHistory.setTaskId(id);
        taskHistory.setTaskOldValue(objectMapper.writeValueAsString(oldTask));
        taskHistory.setTaskNewValue(objectMapper.writeValueAsString(newTask));
        taskHistoryRepository.save(taskHistory);
    }

    public List<TaskResponse> createMultipleTasks(List<Task> tasks) {
        return taskResponseMapper.fromTaskList(taskRepository.saveAll(tasks));
    }

    public List<TaskResponse> findAllByTaskStartDateBetween(TaskDateRange taskDateRange) {
        return taskResponseMapper.fromTaskList(taskRepository.findAllByTaskStartDateBetween(taskDateRange.getTaskFromDate(), taskDateRange.getTaskToDate()));
    }

    public List<TaskResponse> findAllByTaskStatusIn(List<Status> statusList) {
        return taskResponseMapper.fromTaskList(taskRepository.findAllByTaskStatusIn(statusList));
    }

    public List<TaskResponse> findAllByOrderByTaskStartDate(SortType sortType) {
        if (SortType.ASC.equals(sortType)) {
            return taskResponseMapper.fromTaskList(taskRepository.findAllByOrderByTaskStartDateAsc());
        }
        return taskResponseMapper.fromTaskList(taskRepository.findAllByOrderByTaskStartDateDesc());
    }

    public List<TaskResponse> findAllByKeyword(String keyword) {
        return taskResponseMapper.fromTaskList(taskRepository.findAllByKeyword(keyword));
    }

    public List<TaskResponse> findAllByTaskEndDateBetween(int days) {
        LocalDateTime currentDate = LocalDateTime.now();
        LocalDateTime nextDate = currentDate.plusDays(days);

        List<Task> taskList = taskRepository.findAllByTaskEndDateBetween(currentDate, nextDate);
        return taskResponseMapper.fromTaskList(taskList);
    }

    public List<TaskResponse> findAllByTaskPriorityIn(List<Priority> priorityList) {
        return taskResponseMapper.fromTaskList(taskRepository.findAllByTaskPriorityIn(priorityList));
    }

    public TaskResponse getTask(Long id) throws TaskNotFoundException {
        return taskResponseMapper.fromTask(taskRepository.findById(id).orElseThrow(() -> new TaskNotFoundException("Task with id " + id + " not found")));
    }

    public List<TaskResponse> getAllTasks() {
        return taskResponseMapper.fromTaskList(taskRepository.findAll());
    }

    public List<TaskResponse> findAllByRemainingDays() {
        List<Task> tasks = taskRepository.findAll();
        List<TaskResponse> taskResponses = new ArrayList<>();
        for (Task task : tasks) {
            TaskResponse taskResponse = TaskHelper.fromTask(task);
            taskResponse.setTaskRemainingDays(ChronoUnit.DAYS.between(task.getTaskStartDate(), task.getTaskEndDate()));
            taskResponses.add(taskResponse);
        }
        return taskResponses;
    }
}
