package com.deloitte.entity;

import java.time.LocalDate;

import com.deloitte.enums.IssueType;
import com.deloitte.enums.Priority;
import com.deloitte.enums.Status;

import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;


@Entity
public class Issue {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Integer id;
	@NotBlank(message = "Summary is mandatory")
	@Size(max = 200, message = "Summary should not exceed 200 characters")
	private String summary;
	@NotBlank(message = "Description is mandatory")
	@Size(max = 1000, message = "Description should not exceed 1000 characters")
	private String description;
	@NotNull(message = "Priority is mandatory")
	@Enumerated(EnumType.STRING)
	private Priority priority;
	@NotNull(message = "Status is mandatory")
	@Enumerated(EnumType.STRING)
	private Status status;
	@NotNull(message = "Assignee is mandatory")
	private Integer assignee;
	@NotNull(message = "Project is mandatory")
	private Integer project;
	@NotNull(message = "CreatedBy is mandatory")
	private Integer createdBy;
	private LocalDate createdOn;
	private LocalDate lastUpdated;
	@NotBlank(message = "Sprint is mandatory")
	private String sprint;
	@NotNull(message = "Story point is mandatory")
	private Integer storyPoint;
	private String tags;
	@NotNull(message = "Issue type is mandatory")
	@Enumerated(EnumType.STRING)
	private IssueType issuetype;
	
	public IssueType getIssuetype() {
		return issuetype;
	}
	public void setIssueType(IssueType issueType) {
		this.issuetype = issueType;
	}
	
	public Integer getId() {
		return id;
	}
	public void setId(Integer id) {
		this.id = id;
	}
	public String getSummary() {
		return summary;
	}
	public void setSummary(String summary) {
		this.summary = summary;
	}
	public String getDescription() {
		return description;
	}
	public void setDescription(String description) {
		this.description = description;
	}
	public Priority getPriority() {
		return priority;
	}
	public void setPriority(Priority priority) {
		this.priority = priority;
	}
	public Status getStatus() {
		return status;
	}
	public void setStatus(Status status) {
		this.status = status;
	}
	public Integer getAssignee() {
		return assignee;
	}
	public void setAssignee(Integer assignee) {
		this.assignee = assignee;
	}
	public Integer getProject() {
		return project;
	}
	public void setProject(Integer project) {
		this.project = project;
	}
	public Integer getCreatedBy() {
		return createdBy;
	}
	public void setCreatedBy(Integer createdBy) {
		this.createdBy = createdBy;
	}
	public LocalDate getCreatedOn() {
		return createdOn;
	}
	public void setCreatedOn(LocalDate createdOn) {
		this.createdOn = createdOn;
	}
	public LocalDate getLastUpdated() {
		return lastUpdated;
	}
	public void setLastUpdated(LocalDate lastUpdated) {
		this.lastUpdated = lastUpdated;
	}
	public String getSprint() {
		return sprint;
	}
	public void setSprint(String sprint) {
		this.sprint = sprint;
	}
	public Integer getStoryPoint() {
		return storyPoint;
	}
	public void setStoryPoint(Integer storyPoint) {
		this.storyPoint = storyPoint;
	}
	public String getTags() {
		return tags;
	}
	public void setTags(String tags) {
		this.tags = tags;
	}
	
	
	
	
}
