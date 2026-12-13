package com.flowstate.service;

import com.flowstate.model.*;
import org.springframework.stereotype.Service;
import java.util.*;
import java.util.concurrent.atomic.AtomicLong;

@Service
public class IssueManager {
    private final Map<Long, Issue> issues = new LinkedHashMap<>();
    private final AtomicLong ids = new AtomicLong(100);

    public IssueManager() {
        add(new Task(0,"Design Login Page","Create a responsive login page.",Priority.HIGH,IssueStatus.BACKLOG,"Gokul",""));
        add(new Bug(0,"Login Button Not Working","Clicking login does not submit the form.",Priority.CRITICAL,IssueStatus.IN_PROGRESS,"Harini","","High"));
        add(new Task(0,"Create Dashboard","Display project tasks and progress.",Priority.MEDIUM,IssueStatus.REVIEW,"Laxmishre",""));
        add(new Bug(0,"Incorrect Task Count","Completed task count is incorrect.",Priority.HIGH,IssueStatus.DONE,"Gokul","","Medium"));
    }
    public synchronized List<Issue> all(){ return new ArrayList<>(issues.values()); }
    public synchronized Issue add(Issue issue){ issue.setId(ids.incrementAndGet()); issues.put(issue.getId(),issue); return issue; }
    public synchronized Issue update(long id, Issue incoming){
        Issue old=issues.get(id); if(old==null) return null;
        old.setTitle(incoming.getTitle()); old.setDescription(incoming.getDescription());
        old.setPriority(incoming.getPriority()); old.setStatus(incoming.getStatus());
        old.setAssignee(incoming.getAssignee()); old.setDueDate(incoming.getDueDate());
        if(old instanceof Bug && incoming instanceof Bug)
            ((Bug)old).setSeverity(((Bug)incoming).getSeverity());
        return old;
    }
    public synchronized Issue changeStatus(long id, IssueStatus status){
        Issue issue=issues.get(id); if(issue!=null) issue.setStatus(status); return issue;
    }
    public synchronized boolean delete(long id){ return issues.remove(id)!=null; }
}
