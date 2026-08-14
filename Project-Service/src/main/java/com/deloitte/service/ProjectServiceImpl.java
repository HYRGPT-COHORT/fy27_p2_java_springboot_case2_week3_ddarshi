package com.deloitte.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.deloitte.client.UserClient;
import com.deloitte.dto.UserResponse;
import com.deloitte.entity.Project;
import com.deloitte.repository.ProjectRepository;
import com.deloitte.service.ProjectService;
import com.deloitte.exception.ResourceNotFound;

@Service
public class ProjectServiceImpl implements ProjectService {

	@Autowired
	private ProjectRepository projectRepository;
	
	@Autowired
	private UserClient userClient;
	
	@Override
	public Project createProject(Project project) {
		UserResponse user = userClient.getUserById(project.getProjectOwner());
		if (user == null) {
			throw new ResourceNotFound("User with ID " + project.getProjectOwner() + " not found.");
		}
		return projectRepository.save(project);
	}

	@Override
	public List<Project> getAllProjects() {
		return projectRepository.findAll();
	}

	@Override
	public Project getProjectById(Integer projectId) {
		return projectRepository.findById(projectId).orElseThrow(() -> new ResourceNotFound("Project with ID " + projectId + " not found."));
	}

	@Override
	public Project updateProject(Integer projectId, Project project) {
		Project existingProject = projectRepository.findById(projectId).orElseThrow(() -> new ResourceNotFound("Project with ID " + projectId + " not found."));

        existingProject.setProjectName(project.getProjectName());
        existingProject.setProjectOwner(project.getProjectOwner());
        existingProject.setStartDate(project.getStartDate());
        existingProject.setEndDate(project.getEndDate());

        return projectRepository.save(existingProject);
	}

	@Override
	public void deleteProject(Integer projectId) {
		Project existingProject = projectRepository.findById(projectId).orElseThrow(() -> new ResourceNotFound("Project with ID " + projectId + " not found."));
		projectRepository.deleteById(projectId);
		
	}

	@Override
	public List<Project> getProjectsByProjectId(Integer projectId) {
		return null;
	}

	@Override
	public List<Project> getProjectsByProjectOwner(Integer projectOwner) {
		List<Project> projects = projectRepository.findByProjectOwner(projectOwner);
		if (projects.isEmpty()) {
			throw new ResourceNotFound("No projects found for project owner with ID " + projectOwner);
		}
		return projects;
	}

}
