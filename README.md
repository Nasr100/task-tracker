# Task Tracker (Java CLI)

A command-line task manager written in Java,built with Maven.
Supports CRUD operations, filtering, and persistent storage in SQLite db using Hibernate.

## Features

- Add, edit, delete, and list tasks
- Mark tasks as done / in-progress / todo 
- Filter tasks (e.g. by status)
- Persistent storage — tasks are saved to and loaded from `taskDb.db`
- Clean OOP design with separated concerns (model, service, storage, CLI)

## Tech Stack

- **Java** (OOP, collections)
- **Maven** (build & dependency management)
- **Hibernate** for persistence and interacting with database

## Project Structure

```text
src/
 └── main/
      ├── java/taskTracker/  # Java code (Model, Repository, Service, CLI)
      └── resources/         # hibernate.cfg.xml
taskDb.db                    # Persisted SQLite database
pom.xml                      # Maven build file
```

## architecture
![img.png](img.png)

The project follows a layered architecture: The model handles data, the Repository manages Hibernate sessions, the service holds business logic, and the CLI handles user input.

## How to Run

```bash
# Clone the repo
git clone https://github.com/Nasr100/task-tracker.git
cd task-tracker

# Build
mvn clean package

# Run
java -jar target/task-tracker-1.0.jar
````
# What I Learned
  - Structuring a small Java application with clear separation of concerns
  
  - Using Maven for build and dependency management

  - Understanding the Hibernate entity lifecycle (Transient, Persistent, Detached) and using merge instead of the deprecated update method.

  - Working with Hibernate Annotations for ORM

  - Designing a simple CLI interaction loop



