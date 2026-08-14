package com.deloitte.controller;

import java.util.List;


import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.deloitte.entity.Issue;
import com.deloitte.service.IssueService;
import jakarta.validation.Valid;

@RestController
@RequestMapping("/issues")
public class IssueController {

    @Autowired
    private IssueService issueService;

    // Create a new issue
    @PostMapping
    public ResponseEntity<Issue> createIssue(@Valid @RequestBody Issue issue) {

        Issue createdIssue = issueService.createIssue(issue);

        return new ResponseEntity<>(createdIssue, HttpStatus.CREATED);
    }

    // Get all issues
    @GetMapping
    public ResponseEntity<List<Issue>> getAllIssues() {

        List<Issue> issues = issueService.getAllIssues();

        return new ResponseEntity<>(issues, HttpStatus.OK);
    }
    
    //Get issues by assignee ID
    @GetMapping("/assigned/{assigneeId}")
    public ResponseEntity<List<Issue>> getIssuesByAssignee(@PathVariable("assigneeId") Integer assigneeId) {
    	List<Issue> issues = issueService.getIssuesByAssignee(assigneeId);
    	return new ResponseEntity<>(issues,HttpStatus.OK);
    }

    // Get issue by ID
    @GetMapping("/{id}")
    public ResponseEntity<Issue> getIssueById(@PathVariable Integer id) {

        Issue issue = issueService.getIssueById(id);

        if (issue == null) {
            return new ResponseEntity<>(HttpStatus.NOT_FOUND);
        }

        return new ResponseEntity<>(issue, HttpStatus.OK);
    }

    // Update an issue
    @PutMapping("/{id}")
    public ResponseEntity<Issue> updateIssue(@PathVariable Integer id,@Valid @RequestBody Issue issue) {

        Issue updatedIssue = issueService.updateIssue(id, issue);

        if (updatedIssue == null) {
            return new ResponseEntity<>(HttpStatus.NOT_FOUND);
        }

        return new ResponseEntity<>(updatedIssue, HttpStatus.OK);
    }

    @GetMapping("/project/{projectId}")
    public ResponseEntity<List<Issue>> getIssuesByProjectId(@PathVariable Integer projectId) {
		List<Issue> issues = issueService.getIssuesByProjectId(projectId);
		return new ResponseEntity<>(issues, HttpStatus.OK);
	}
    
    // Delete an issue
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteIssue(@PathVariable Integer id) {
    	Issue existingIssue = issueService.getIssueById(id);
    	
    	if (existingIssue == null) {
			return new ResponseEntity<>(HttpStatus.NOT_FOUND);
		}

        issueService.deleteIssue(id);

        return new ResponseEntity<>(HttpStatus.NO_CONTENT);
    }
   
}