package com.example.task.taskApp.mapper;

import com.example.task.taskApp.entity.TaskHistory;
import com.example.task.taskApp.model.request.TaskHistoryRequest;
import org.mapstruct.*;

@Mapper(componentModel = "spring")
public interface TaskHistoryMapper {
    TaskHistory from(TaskHistoryRequest taskHistoryRequest);
}
