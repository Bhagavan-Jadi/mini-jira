package com.jadi.mini_jira.controller;

import com.jadi.mini_jira.dto.AddProjectMemberRequest;
import com.jadi.mini_jira.dto.CreateProjectRequest;
import com.jadi.mini_jira.dto.ProjectResponse;
import com.jadi.mini_jira.service.ProjectService;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/projects")
public class ProjectController {

    private final ProjectService projectService;

    public ProjectController(ProjectService projectService) {
        this.projectService = projectService;
    }

    @PreAuthorize("hasAnyAuthority('ROLE_ADMIN','ROLE_MANAGER')")
    @PostMapping
    public ResponseEntity<?> createProject(@Valid @RequestBody CreateProjectRequest request) {

        projectService.createProject(request);
        return ResponseEntity.ok("Project created successfully");
    }

    @GetMapping
    public ResponseEntity<List<ProjectResponse>> getAllProjects() {
        return ResponseEntity.ok(projectService.getAllProjects());
    }

    @PreAuthorize("hasAnyAuthority('ROLE_ADMIN','ROLE_MANAGER')")
    @PutMapping("/{projectId}/members")
    public ResponseEntity<String> addMember(@PathVariable Long projectId,
                                            @Valid @RequestBody AddProjectMemberRequest request) {

        projectService.addMember(projectId, request.getUserId());

        return ResponseEntity.ok("Member added to Project");
    }
}
