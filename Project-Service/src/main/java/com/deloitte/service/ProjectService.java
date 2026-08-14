package com.deloitte.service;

import java.util.List;

import com.deloitte.entity.Project;

public interface ProjectService {

	Project createProject(Project project);
	List<Project> getAllProjects();
	Project getProjectById(Integer projectId);
	Project updateProject(Integer projectId, Project project);
	void deleteProject(Integer projectId);
	List<Project> getProjectsByProjectId(Integer projectId);
	List<Project> getProjectsByProjectOwner(Integer projectOwner);
}
