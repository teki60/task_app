package com.example.task.taskApp.helper;

import com.example.task.taskApp.entity.Task;
import com.example.task.taskApp.model.request.TaskRequest;
import com.example.task.taskApp.model.response.TaskResponse;
import lombok.*;

//@Data
@RequiredArgsConstructor
public class TaskHelper {


    public static Task fromTaskRequest(TaskRequest taskRequest){
        Task task = new Task();
        task.setTaskTitle(taskRequest.getTaskTitle());
        task.setTaskDescription(taskRequest.getTaskDescription());
        task.setTaskStartDate(taskRequest.getTaskStartDate());
        task.setTaskEndDate(taskRequest.getTaskEndDate());
        task.setTaskStatus(taskRequest.getTaskStatus());
        task.setTaskPriority(taskRequest.getTaskPriority());

        return task;
    }

    public static TaskResponse fromTask(Task task){
        TaskResponse taskResponse = new TaskResponse();
        taskResponse.setTaskTitle(task.getTaskTitle());
        taskResponse.setTaskDescription(task.getTaskDescription());
        taskResponse.setTaskStartDate(task.getTaskStartDate());
        taskResponse.setTaskEndDate(task.getTaskEndDate());
        taskResponse.setTaskStatus(task.getTaskStatus());
        taskResponse.setTaskPriority(task.getTaskPriority());
        taskResponse.setTaskUpdatedOn(task.getTaskUpdatedOn());
        taskResponse.setTaskCreatedOn(task.getTaskCreatedOn());

        return taskResponse;
    }

    public static void updateFromTaskRequest(TaskRequest taskRequest, Task task){
        if(taskRequest.getTaskTitle()!=null){
            task.setTaskTitle(taskRequest.getTaskTitle());
        }
        if(taskRequest.getTaskDescription() != null){
            task.setTaskDescription(taskRequest.getTaskDescription());
        }
        if(taskRequest.getTaskStatus() != null){
            task.setTaskStatus(taskRequest.getTaskStatus());
        }
        if(taskRequest.getTaskPriority() != null){
            task.setTaskPriority(taskRequest.getTaskPriority());
        }
        if(taskRequest.getTaskStartDate() != null){
            task.setTaskStartDate(taskRequest.getTaskStartDate());
        }
        if(taskRequest.getTaskEndDate() != null){
            task.setTaskEndDate(taskRequest.getTaskEndDate());
        }
    }
}
