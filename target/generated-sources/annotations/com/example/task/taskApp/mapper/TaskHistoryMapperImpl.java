package com.example.task.taskApp.mapper;

import com.example.task.taskApp.entity.TaskHistory;
import com.example.task.taskApp.model.request.TaskHistoryRequest;
import javax.annotation.processing.Generated;
import org.springframework.stereotype.Component;

@Generated(
    value = "org.mapstruct.ap.MappingProcessor",
    date = "2025-08-20T01:47:27+0530",
    comments = "version: 1.5.5.Final, compiler: javac, environment: Java 24.0.1 (Oracle Corporation)"
)
@Component
public class TaskHistoryMapperImpl implements TaskHistoryMapper {

    @Override
    public TaskHistory from(TaskHistoryRequest taskHistoryRequest) {
        if ( taskHistoryRequest == null ) {
            return null;
        }

        TaskHistory taskHistory = new TaskHistory();

        taskHistory.setId( taskHistoryRequest.getId() );
        taskHistory.setTaskID( taskHistoryRequest.getTaskID() );
        taskHistory.setTaskAction( taskHistoryRequest.getTaskAction() );
        taskHistory.setTimestamp( taskHistoryRequest.getTimestamp() );
        taskHistory.setTaskOldValue( taskHistoryRequest.getTaskOldValue() );
        taskHistory.setTaskNewValue( taskHistoryRequest.getTaskNewValue() );

        return taskHistory;
    }
}
