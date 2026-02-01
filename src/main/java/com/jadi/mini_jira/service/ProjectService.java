package com.jadi.mini_jira.service;

import com.jadi.mini_jira.dto.CreateProjectRequest;
import com.jadi.mini_jira.dto.ProjectResponse;
import com.jadi.mini_jira.entity.Project;
import com.jadi.mini_jira.entity.User;
import com.jadi.mini_jira.repository.ProjectRepository;
import com.jadi.mini_jira.repository.UserRepository;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.core.parameters.P;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ProjectService {

    private final ProjectRepository projectRepository;
    private final UserRepository userRepository;

    public ProjectService(ProjectRepository projectRepository, UserRepository userRepository) {
        this.projectRepository = projectRepository;
        this.userRepository = userRepository;
    }

    public void createProject(CreateProjectRequest request) {

        if(projectRepository.existsByName(request.getName())) {
            throw new RuntimeException("Project already exists");
        }

        String username = SecurityContextHolder.getContext()
                .getAuthentication()
                .getName();

        User user = userRepository.findByUsername(username)
                .orElseThrow(() -> new RuntimeException("User not found"));

        Project project = new Project();

        project.setName(request.getName());
        project.setDescription(request.getDescription());
        project.setCreatedBy(user);

        projectRepository.save(project);


    }

    public List<ProjectResponse> getAllProjects() {

        return projectRepository.findAll()
                .stream()
                .map(p -> new ProjectResponse(
                        p.getId(),
                        p.getName(),
                        p.getDescription(),
                        p.getCreatedBy().getUsername(),
                        p.getCreatedAt()
                ))
                .toList();
    }

    public void addMember(Long projectId,Long userId) {

        Project project = projectRepository.findById(projectId)
                .orElseThrow(() -> new RuntimeException("Project Not Found"));

        User user = userRepository.findById(userId)
                .orElseThrow(() ->new RuntimeException("User Not Found"));

        project.getMembers().add(user);
        projectRepository.save(project);

    }
}
