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

import com.deloitte.entity.Project;
import com.deloitte.service.ProjectService;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/projects")
public class ProjectController {

    @Autowired
    private ProjectService projectService;
   

    // Create Project
    @PostMapping
    public ResponseEntity<Project> createProject(@Valid @RequestBody Project project) {

        Project createdProject = projectService.createProject(project);

        return new ResponseEntity<>(createdProject, HttpStatus.CREATED);
    }

    // Get All Projects
    @GetMapping("/all")
    public ResponseEntity<List<Project>> getAllProjects() {

        List<Project> projects = projectService.getAllProjects();

        return new ResponseEntity<>(projects, HttpStatus.OK);
    }

    // Get Project By ID
    @GetMapping("/{id}")
    public ResponseEntity<Project> getProjectById(@PathVariable Integer id) {

        Project project = projectService.getProjectById(id);

        return new ResponseEntity<>(project, HttpStatus.OK);
    }
    
    @GetMapping("/owner/{ownerId}")
    public ResponseEntity<List<Project>> getProjectsByProjectOwner(@PathVariable Integer ownerId) {
		List<Project> projects = projectService.getProjectsByProjectOwner(ownerId);
		return new ResponseEntity<>(projects, HttpStatus.OK);
	}

    // Update Project
    @PutMapping("/update/{id}")
    public ResponseEntity<Project> updateProject(@PathVariable Integer projectId,@Valid @RequestBody Project project) {

        Project updatedProject = projectService.updateProject(projectId, project);

        return new ResponseEntity<>(updatedProject, HttpStatus.OK);
    }

    // Delete Project
    @DeleteMapping("/delete/{id}")
    public ResponseEntity<Void> deleteProject(@PathVariable Integer projectId) {

        projectService.deleteProject(projectId);

        return new ResponseEntity<>(HttpStatus.NO_CONTENT);
    }
}