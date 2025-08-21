package com.example.task.taskApp.mapper;

import com.example.task.taskApp.entity.TaskHistory;
import com.example.task.taskApp.model.response.TaskHistoryResponse;
import org.mapstruct.*;

import java.util.List;

@Mapper(componentModel = "spring")
public interface TaskHistoryMapper {

    TaskHistoryResponse fromTaskHistory(TaskHistory taskHistory);

    List<TaskHistoryResponse> fromTaskHistoryList(List<TaskHistory> taskHistoryList);

}
