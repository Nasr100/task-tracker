package main.java.taskTracker.service;

import main.java.taskTracker.Repository.TaskRepo;
import main.java.taskTracker.model.Task;

import java.sql.SQLException;
import java.util.ArrayList;

public class TaskService {
    private final TaskRepo taskRepo;
    public TaskService(TaskRepo taskrepo){
       this.taskRepo = taskrepo;
    }

     public void listTasksPerStatus(ArrayList<Task> tasks, String status) {
        int taskCount = 0;
        for(Task T: tasks) {
            if(status.equals(T.getStatus())) {
                System.out.println("id: "+T.getId());
                System.out.println("description: "+T.getDescription());
                System.out.println("status: "+T.getStatus());
                System.out.println("createdAt: "+T.getCreatedAt());
                System.out.println("updatedAt: "+T.getUpdatedAt());
                System.out.println("==============================================");
                taskCount++;
            }
        }
        if(taskCount<=0) {
            System.out.println(status+"Tasks Not found");
        }else{
            System.out.println(taskCount+" "+status+" Tasks found");
        }

    }

    public void markAsStatus(int id,String status) throws SQLException {
        Task t = this.taskRepo.selectTaskById(id);
        if(t!=null){
            t.setStatus(status);
            this.taskRepo.updateTask(id,t);
        }
    }

    public void listAllTasks() {
        ArrayList<Task> tasks = this.taskRepo.selectAllTasks();

       if(!tasks.isEmpty()){
           for(Task T: tasks) {
               System.out.println("id: "+T.getId());
               System.out.println("description: "+T.getDescription());
               System.out.println("status: "+T.getStatus());
               System.out.println("createdAt: "+T.getCreatedAt());
               System.out.println("updatedAt: "+T.getUpdatedAt());
               System.out.println("==============================================");

           }
       }else {
           System.out.println("No Tasks found");
       }

    }

    public int deleteTask(int id){
        return taskRepo.removeTask(id);
    }

}
