package main.java.taskTracker;
import java.util.Scanner;

import main.java.taskTracker.Repository.TaskRepo;
import main.java.taskTracker.model.Task;
import main.java.taskTracker.service.TaskService;


public class TaskTracker {

//	private static ArrayList<Task> tasks = new ArrayList<>();

    public static void main(String[] args) {

		TaskRepo tr = new TaskRepo();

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
										case "add" 		: tr.save(addTask()); //add task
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
									 						case "done", "in-progress", "todo": 	ts.listTasksPerStatus(tr.findAll(), arguments[1]);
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
												Task oldTask = tr.findbyId(x);
												Task newTask = addTask();
												oldTask.setDescription(newTask.getDescription());
												oldTask.setName(newTask.getName());
												tr.update(oldTask);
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
