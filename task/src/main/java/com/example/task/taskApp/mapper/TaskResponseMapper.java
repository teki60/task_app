package com.example.task.taskApp.mapper;

import com.example.task.taskApp.entity.Task;
import com.example.task.taskApp.model.request.TaskRequest;
import com.example.task.taskApp.model.response.TaskResponse;
import org.mapstruct.*;

import java.util.List;

@Mapper(componentModel = "spring")
public interface TaskResponseMapper {

    TaskResponse fromTask(Task task);

    List<TaskResponse> fromTaskList(List<Task> taskList);


    @BeanMapping(nullValuePropertyMappingStrategy = NullValuePropertyMappingStrategy.IGNORE)
    void updateTaskFromRequest(TaskRequest request, @MappingTarget Task task);

}