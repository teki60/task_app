package com.example.task.taskApp.service;

import com.example.task.taskApp.mapper.TaskHistoryMapper;
import com.example.task.taskApp.model.response.TaskHistoryResponse;
import com.example.task.taskApp.repository.TaskHistoryRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class TaskHistoryService {
    
    private final TaskHistoryMapper taskHistoryMapper;

    private final TaskHistoryRepository taskHistoryRepository;

    public List<TaskHistoryResponse> getHistoryById(Long taskId) {
        return taskHistoryMapper.fromTaskHistoryList(taskHistoryRepository.findAllByTaskId(taskId));
    }

}
