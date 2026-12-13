package com.flowstate.model;

public class Bug extends Issue {
    private String severity;
    public Bug() {}
    public Bug(long id, String title, String description, Priority priority,
               IssueStatus status, String assignee, String dueDate, String severity) {
        super(id,title,description,priority,status,assignee,dueDate);
        this.severity=severity;
    }
    public String getSeverity(){return severity;}
    public void setSeverity(String severity){this.severity=severity;}
    @Override public String getTypeDetails(){ return "Bug"; }
}
