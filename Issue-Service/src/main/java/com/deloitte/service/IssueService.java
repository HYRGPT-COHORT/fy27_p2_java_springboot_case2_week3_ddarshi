package com.deloitte.service;

import java.util.List;

import com.deloitte.entity.Issue;

public interface IssueService {
	
	Issue createIssue(Issue issue);
	List<Issue> getAllIssues();
	Issue getIssueById(Integer id);
	Issue updateIssue(Integer id, Issue issue);
	void deleteIssue(Integer id);
	List<Issue> getIssuesByAssignee(Integer assigneeId);
	List<Issue> getIssuesByProjectId(Integer projectId);

}
