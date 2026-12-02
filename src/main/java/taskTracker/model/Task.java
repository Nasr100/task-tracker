package main.java.taskTracker.model;
import jakarta.persistence.*;
import org.hibernate.annotations.CreationTimestamp;
import org.hibernate.annotations.UpdateTimestamp;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;


@Entity
@Table(name = "task")
public class Task {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	long id ;
	@Column(name = "name")
	String name;
	@Column(name = "task_status")
	String status;
	@Column(name = "description")
	String description;
	@CreationTimestamp
	@Column(name = "created_at",updatable = false)
	String createdAt;
	@UpdateTimestamp
	@Column(name = "updated_at")
	String updatedAt;
	public Task(){}
	public Task(String desc,String name){
		this.name=name;
		this.description = desc;
		this.status = "todo";
//		LocalDateTime dateTime = LocalDateTime.now(); //get the time now
//		DateTimeFormatter myFormatObj = DateTimeFormatter.ofPattern("dd-MM-yyyy HH:mm:ss"); //format it
//		this.createdAt = dateTime.format(myFormatObj); //assign it to the attribute
//		this.updatedAt = "No updates";
	}

	public Task(String desc,String name,long id,String status,String created_at,String updated_at){
		this.id=id;
		this.name=name;
		this.description = desc;
		this.status = status;
		this.createdAt = created_at;
		this.updatedAt = updated_at;
	}

	public void setId(long id) {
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

	public long getId() {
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
