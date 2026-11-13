package taskTracker.model;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;



public class Task {
	int id = 0;
	String name;
	String status;
	String description ;
	String createdAt;
	String updatedAt = null;
	
	public Task(String desc,String name){
		id=id+1;
		this.name=name;
		this.description = desc;
		this.status = "todo";
		LocalDateTime dateTime = LocalDateTime.now(); //get the time now
		DateTimeFormatter myFormatObj = DateTimeFormatter.ofPattern("dd-MM-yyyy HH:mm:ss"); //format it
		this.createdAt = dateTime.format(myFormatObj); //assign it to the attribute
		this.updatedAt = "No updates";
	}

	public Task(String desc,String name,int id,String status,String created_at,String updated_at){
		id=id+1;
		this.name=name;
		this.description = desc;
		this.status = status;
		this.createdAt = created_at;
		this.updatedAt = updated_at;
	}



	public void setId(int id) {
		this.id=id;
	}
	public void setUpdateDate() {
		LocalDateTime dateTime = LocalDateTime.now();
		DateTimeFormatter myFormatObj = DateTimeFormatter.ofPattern("dd-MM-yyyy HH:mm:ss");
		this.updatedAt = dateTime.format(myFormatObj);
	}
	public void setDescription(String desc) {
		this.description = desc;
	}
	public void setStatus(String status) {
		this.status = status;
	}
	public String getStatus() {
		return this.status;
	}
	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public int getId() {
		return this.id;
	}

	public String getDescription() {
		return description;
	}

	public String getCreatedAt() {
		return createdAt;
	}

	public String getUpdatedAt() {
		return updatedAt;
	}
}
