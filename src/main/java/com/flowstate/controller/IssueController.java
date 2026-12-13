package com.flowstate.controller;

import com.flowstate.model.*;
import com.flowstate.service.IssueManager;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/issues")
@CrossOrigin(origins = "*")
public class IssueController {
    private final IssueManager manager;
    public IssueController(IssueManager manager){ this.manager=manager; }

    @GetMapping public List<Issue> all(){ return manager.all(); }

    @PostMapping public Issue create(@RequestBody IssueRequest r){
        if("BUG".equalsIgnoreCase(r.type))
            return manager.add(new Bug(0,r.title,r.description,r.priority,r.status,r.assignee,r.dueDate,r.severity));
        return manager.add(new Task(0,r.title,r.description,r.priority,r.status,r.assignee,r.dueDate));
    }

    @PutMapping("/{id}") public Issue update(@PathVariable long id,@RequestBody IssueRequest r){
        Issue old=manager.all().stream().filter(i->i.getId()==id).findFirst().orElse(null);
        if(old==null) return null;
        Issue incoming = old instanceof Bug
            ? new Bug(id,r.title,r.description,r.priority,r.status,r.assignee,r.dueDate,r.severity)
            : new Task(id,r.title,r.description,r.priority,r.status,r.assignee,r.dueDate);
        return manager.update(id,incoming);
    }

    @PatchMapping("/{id}/status") public Issue status(@PathVariable long id,@RequestBody StatusRequest r){
        return manager.changeStatus(id,r.status);
    }
    @DeleteMapping("/{id}") public void delete(@PathVariable long id){ manager.delete(id); }

    public static class IssueRequest {
        public String type,title,description,assignee,dueDate,severity;
        public Priority priority=Priority.MEDIUM;
        public IssueStatus status=IssueStatus.BACKLOG;
    }
    public static class StatusRequest { public IssueStatus status; }
}
