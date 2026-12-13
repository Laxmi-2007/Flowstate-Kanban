package com.flowstate.model;

public abstract class Issue {
    private long id;
    private String title;
    private String description;
    private Priority priority;
    private IssueStatus status;
    private String assignee;
    private String dueDate;

    public Issue() {}
    public Issue(long id, String title, String description, Priority priority,
                 IssueStatus status, String assignee, String dueDate) {
        this.id=id; this.title=title; this.description=description;
        this.priority=priority; this.status=status; this.assignee=assignee; this.dueDate=dueDate;
    }
    public abstract String getTypeDetails();
    public long getId(){return id;} public void setId(long v){id=v;}
    public String getTitle(){return title;} public void setTitle(String v){title=v;}
    public String getDescription(){return description;} public void setDescription(String v){description=v;}
    public Priority getPriority(){return priority;} public void setPriority(Priority v){priority=v;}
    public IssueStatus getStatus(){return status;} public void setStatus(IssueStatus v){status=v;}
    public String getAssignee(){return assignee;} public void setAssignee(String v){assignee=v;}
    public String getDueDate(){return dueDate;} public void setDueDate(String v){dueDate=v;}
}
