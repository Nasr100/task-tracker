package taskTracker;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileWriter;
import java.io.IOException;
import java.lang.reflect.Type;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Scanner;
import com.google.gson.Gson;
import com.google.gson.reflect.TypeToken;
import taskTracker.Repository.TaskRepo;
import taskTracker.model.Task;
import taskTracker.service.TaskService;


public class TaskTracker {

//	private static ArrayList<Task> tasks = new ArrayList<>();

    public static void main(String[] args) {

		TaskRepo tr = new TaskRepo(DB.getConnection());
		TaskService ts = new TaskService(tr);

		//File tasksFile = createFile();
		Scanner scanner = new Scanner(System.in);
		String s;
		help();
		System.out.print("Enter a cmd : ");
			s = scanner.nextLine();
			 while( !s.equals("exit"))
			 {

				 if(s.equals("help")) {
					 help();
				 }else {
                     String[] arguments = s.split(" ");

					 switch(arguments.length) {
					 	case 1	:switch(arguments[0]) 
					 			{
					 					case "list-all"	:	ts.listAllTasks();
					 									break;
										case "add" 		: tr.insertTask(addTask()); //add task
														System.out.println("Task added succefully!!");
														break;
					 					default		: 	System.out.println("instruction introuvable");
					 									System.out.println("tap help for instructions use");
					 			}
					 			break;
					 			
					 	case 2	:switch(arguments[0]) 
					 			{

						 									
						 				case "delete"	:	
						 								try{
						 									int x = Integer.parseInt(arguments[1]);
					 										ts.deleteTask(x);//delete task
						 								}catch(Exception e){
						 									System.out.println("argument needs to be a number");
						 									System.out.println("tap help for instructions use");
						 								}
			 											break;
			 											
							 			case "list"		:switch(arguments[1]) 
							 							{
									 						case "done"			: 	ts.listTasksPerStatus(tr.selectAllTasks(), arguments[1]);
									 												break;
							 								case "in-progress"	:	ts.listTasksPerStatus(tr.selectAllTasks(), arguments[1]);
							 														break;
							 								case "todo"			:	ts.listTasksPerStatus(tr.selectAllTasks(), arguments[1]);
							 														break;
							 								default				:	System.out.println("argument error");
							 														System.out.println("tap help for instructions use");					
							 							}
							 							break;
							 							
							 			case "mark-done":try
							 							{
							 								ts.markAsStatus(Integer.parseInt(arguments[1]),"done");
							 							}catch(Exception e) {
							 								System.out.println("argument need to be a number");
	 														System.out.println("tap help for instructions use");
							 							}
							 							break;
							 			case "mark-in-progress":try
			 													{
			 														ts.markAsStatus(Integer.parseInt(arguments[1]),"in-progress");
			 													}catch(Exception e) {
											System.out.println("tap help for instructions use");
										}
							 									break;
									case "update" : try{ //update just the name and desc
												int x = Integer.parseInt(arguments[1]);
												Task newTask = addTask();
												tr.updateTask(x,newTask);
									}catch (Exception e){
										System.out.println("update {task_id}");
										System.out.println("tap help for instructions use");
									}
					 			}
					 			break;
					 }
				}
				 System.out.print("Enter a cmd : ");
				 s = (String)scanner.nextLine();
			}

			 scanner.close();

	}

	static public void help() {
		System.out.println("--------------------------------------------");

		System.out.println("list all tasks			: list-all");
		System.out.println("list in-progress tasks 	: list in-progress");
		System.out.println("list finished tasks		: list done");
		System.out.println("list unfinished tasks	: list todo");
		System.out.println("list in-progress tasks	: list in-progress");
		System.out.println("mark task Done			: mark-done id");
		System.out.println("mark task in-progress	: mark-in-progress id");
		System.out.println("mark task Todo			: mark-todo id");
		System.out.println("add task 				: add ");
		System.out.println("update task 			: update id ");
		System.out.println("delete task				: delete id ");
		
		System.out.println("--------------------------------------------");
	
	}

	static public Task addTask(){
		System.out.println("----------------------Enter TASK----------------------");
		Scanner scanner = new Scanner(System.in);
		System.out.println("Task Name			: ");
		String taskName = scanner.nextLine();
		System.out.println("Task Description			: ");
		String taskDesc = scanner.nextLine();
        return new Task(taskDesc,taskName);
	}

}
