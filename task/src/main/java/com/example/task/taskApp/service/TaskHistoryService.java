package com.example.task.taskApp.service;

import com.example.task.taskApp.entity.TaskHistory;
import com.example.task.taskApp.mapper.TaskHistoryMapper;
import com.example.task.taskApp.model.request.TaskHistoryRequest;
import com.example.task.taskApp.repository.TaskHistoryRepository;
import lombok.NoArgsConstructor;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.w3c.dom.Text;

import java.time.LocalDateTime;

@Service
@RequiredArgsConstructor
public class TaskHistoryService {

    private final TaskHistoryMapper taskHistoryMapper;

    private final TaskHistoryRepository taskHistoryRepository;

    public void updateTaskHistory(TaskHistoryRequest taskHistoryRequest){
        TaskHistory taskHistory = taskHistoryMapper.from(taskHistoryRequest);
        System.out.println("inside update task history");
        System.out.println(taskHistory);
        taskHistoryRepository.save(taskHistory);
    }
}
