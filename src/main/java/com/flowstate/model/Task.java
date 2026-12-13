package com.flowstate.model;

public class Task extends Issue {
    public Task() {}
    public Task(long id, String title, String description, Priority priority,
                IssueStatus status, String assignee, String dueDate) {
        super(id,title,description,priority,status,assignee,dueDate);
    }
    @Override public String getTypeDetails(){ return "Task"; }
}
