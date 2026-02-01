package com.jadi.mini_jira.service;

import com.jadi.mini_jira.dto.CreateIssueRequest;
import com.jadi.mini_jira.dto.IssueResponse;
import com.jadi.mini_jira.entity.Issue;
import com.jadi.mini_jira.entity.Project;
import com.jadi.mini_jira.entity.User;
import com.jadi.mini_jira.enums.IssueStatus;
import com.jadi.mini_jira.repository.IssueRepository;
import com.jadi.mini_jira.repository.ProjectRepository;
import com.jadi.mini_jira.repository.UserRepository;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class IssueService {

    private final IssueRepository issueRepository;

    private final ProjectRepository projectRepository;

    private final UserRepository userRepository;

    public IssueService(IssueRepository issueRepository, ProjectRepository projectRepository, UserRepository userRepository) {
        this.issueRepository = issueRepository;
        this.projectRepository = projectRepository;
        this.userRepository = userRepository;
    }


    public void createIssue(CreateIssueRequest request) {


        String username = SecurityContextHolder.getContext().getAuthentication().getName();

        User creator = userRepository.findByUsername(username)
                .orElseThrow();

        Project project = projectRepository.findById(request.getProjectId())
                .orElseThrow();

        Issue issue = new Issue();

        issue.setTitle(request.getTitle());
        issue.setDescription(request.getDescription());
        issue.setType(request.getType());
        issue.setProject(project);
        issue.setCreatedBy(creator);

        issueRepository.save(issue);

    }

    public void assignIssue(Long issueId,Long userId) {

        Issue issue = issueRepository.findById(issueId)
                .orElseThrow(() -> new RuntimeException("Issue Not Found"));

        User assignee = userRepository.findById(userId)
                .orElseThrow(() -> new RuntimeException("Assignee Not Found"));

        issue.setAssignee(assignee);
        issueRepository.save(issue);
    }

    public void updateStatus(Long issueId, IssueStatus status) {

        String username = SecurityContextHolder.getContext().getAuthentication().getName();

        Issue issue = issueRepository.findById(issueId)
                .orElseThrow();

        if(issue.getAssignee() == null || !issue.getAssignee().getUsername().equals(username)) {
            throw new IllegalStateException("Only assignee can update issue status");
        }

        issue.setStatus(status);
        issueRepository.save(issue);
    }

    public List<IssueResponse> getIssuesByProject(Long projectId) {

        String username = SecurityContextHolder.getContext().getAuthentication().getName();

        Project project = projectRepository.findByIdAndMemberUsername(projectId,username)
                .orElseThrow(() -> new IllegalStateException("You are not a member of this Project"));

        return issueRepository.findByProjectId(projectId)
                .stream()
                .map(issue -> new IssueResponse(

                        issue.getId(),
                        issue.getTitle(),
                        issue.getDescription(),
                        issue.getType(),
                        issue.getStatus(),
                        issue.getProject().getName(),
                        issue.getAssignee() != null ? issue.getAssignee().getUsername() : null,
                        issue.getCreatedBy().getUsername(),
                        issue.getCreatedAt()



                )).toList();
    }

    public List<IssueResponse> getMyIssues() {

        String username = SecurityContextHolder.getContext().getAuthentication().getName();

        return issueRepository.findByAssigneeUsername(username)
                .stream()
                .map(issue -> new IssueResponse(
                        issue.getId(),
                        issue.getTitle(),
                        issue.getDescription(),
                        issue.getType(),
                        issue.getStatus(),
                        issue.getProject().getName(),
                        issue.getAssignee() != null ? issue.getAssignee().getUsername() : null,
                        issue.getCreatedBy().getUsername(),
                        issue.getCreatedAt()
                )).toList();
    }
}
