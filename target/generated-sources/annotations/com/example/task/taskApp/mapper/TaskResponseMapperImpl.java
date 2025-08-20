package com.example.task.taskApp.mapper;

import com.example.task.taskApp.entity.Task;
import com.example.task.taskApp.model.request.TaskRequest;
import com.example.task.taskApp.model.response.TaskResponse;
import java.util.ArrayList;
import java.util.List;
import javax.annotation.processing.Generated;
import org.springframework.stereotype.Component;

@Generated(
    value = "org.mapstruct.ap.MappingProcessor",
    date = "2025-08-20T01:11:49+0530",
    comments = "version: 1.5.5.Final, compiler: javac, environment: Java 24.0.1 (Oracle Corporation)"
)
@Component
public class TaskResponseMapperImpl implements TaskResponseMapper {

    @Override
    public TaskResponse fromTask(Task task) {
        if ( task == null ) {
            return null;
        }

        TaskResponse taskResponse = new TaskResponse();

        return taskResponse;
    }

    @Override
    public List<TaskResponse> fromTaskList(List<Task> taskList) {
        if ( taskList == null ) {
            return null;
        }

        List<TaskResponse> list = new ArrayList<TaskResponse>( taskList.size() );
        for ( Task task : taskList ) {
            list.add( fromTask( task ) );
        }

        return list;
    }

    @Override
    public void updateTaskFromRequest(TaskRequest request, Task task) {
        if ( request == null ) {
            return;
        }
    }
}
