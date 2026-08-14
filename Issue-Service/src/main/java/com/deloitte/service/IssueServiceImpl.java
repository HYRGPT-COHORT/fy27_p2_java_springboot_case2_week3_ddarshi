package com.deloitte.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.deloitte.entity.Issue;
import com.deloitte.repository.IssueRepository;
import com.deloitte.service.IssueService;
import com.deloitte.exception.ResourceNotFound;

@Service
public class IssueServiceImpl implements IssueService{

	@Autowired
	private IssueRepository issueRepository;
	
	@Override
	public Issue createIssue(Issue issue) {
		return issueRepository.save(issue);
	}

	@Override
	public List<Issue> getAllIssues() {
		return issueRepository.findAll();
	}

	@Override
	public Issue getIssueById(Integer id) {

	    return issueRepository.findById(id).orElseThrow(() -> new ResourceNotFound("Issue not found with id: " + id));
	}

	@Override
    public Issue updateIssue(Integer id, Issue issue) {

        Issue existingIssue = issueRepository.findById(id).orElseThrow(() -> new ResourceNotFound("Issue not found with id: " + id));


        existingIssue.setSummary(issue.getSummary());
        existingIssue.setDescription(issue.getDescription());
        existingIssue.setPriority(issue.getPriority());
        existingIssue.setStatus(issue.getStatus());
        existingIssue.setAssignee(issue.getAssignee());
        existingIssue.setProject(issue.getProject());
        existingIssue.setSprint(issue.getSprint());
        existingIssue.setStoryPoint(issue.getStoryPoint());
        existingIssue.setTags(issue.getTags());
        existingIssue.setIssueType(issue.getIssuetype());
        existingIssue.setLastUpdated(issue.getLastUpdated());

        return issueRepository.save(existingIssue);
    }

	@Override
	public void deleteIssue(Integer id) {
		Issue existingIssue = issueRepository.findById(id).orElseThrow(() -> new ResourceNotFound("Issue not found with id: " + id));
		issueRepository.deleteById(id);
		
	}

	@Override
	public List<Issue> getIssuesByAssignee(Integer assigneeId) {
		return issueRepository.findByAssignee(assigneeId);
	}

	@Override
	public List<Issue> getIssuesByProjectId(Integer projectId) {
		return issueRepository.findByProject(projectId);
	}

}
