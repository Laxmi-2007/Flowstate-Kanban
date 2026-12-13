# Flowstate – Kanban Task & Bug Tracker

## Requirements
- JDK 17 or newer
- Apache Maven 3.9 or newer

## Run
Open a terminal in this folder and run:
```bash
mvn spring-boot:run
```
Then open http://localhost:8080

## OOP concepts
- Encapsulation: private fields with getters/setters in Issue and User.
- Inheritance: Task and Bug extend the abstract Issue class.
- Abstraction: Issue declares the abstract getTypeDetails() method.
- Polymorphism: Task and Bug override getTypeDetails().
- Composition: IssueManager owns and manages a collection of Issue objects.

Data is stored in memory and resets when the application restarts.
