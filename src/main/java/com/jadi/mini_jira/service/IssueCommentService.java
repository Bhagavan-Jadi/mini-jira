package com.jadi.mini_jira.service;

import com.jadi.mini_jira.dto.CommentResponse;
import com.jadi.mini_jira.entity.Issue;
import com.jadi.mini_jira.entity.IssueComment;
import com.jadi.mini_jira.entity.User;
import com.jadi.mini_jira.repository.IssueCommentRepository;
import com.jadi.mini_jira.repository.IssueRepository;
import com.jadi.mini_jira.repository.ProjectRepository;
import com.jadi.mini_jira.repository.UserRepository;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class IssueCommentService {

    private final IssueRepository issueRepository;

    private final ProjectRepository projectRepository;

    private final UserRepository userRepository;

    private final IssueCommentRepository issueCommentRepository;

    public IssueCommentService(IssueRepository issueRepository,
                               ProjectRepository projectRepository,
                               UserRepository userRepository, IssueCommentRepository issueCommentRepository) {
        this.issueRepository = issueRepository;
        this.projectRepository = projectRepository;
        this.userRepository = userRepository;
        this.issueCommentRepository = issueCommentRepository;
    }

    public void addComment(Long issueId,String content) {

        String username = SecurityContextHolder.getContext().getAuthentication().getName();

        Issue issue = issueRepository.findById(issueId)
                .orElseThrow(() -> new RuntimeException("Issue Not Found"));

        projectRepository.findByIdAndMemberUsername(
                issue.getProject().getId(),username)
                .orElseThrow(() -> new IllegalStateException("Not a project Member"));

        User user = userRepository.findByUsername(username)
                .orElseThrow(() -> new RuntimeException("User Not Found"));

        IssueComment issueComment = new IssueComment();

        issueComment.setIssue(issue);
        issueComment.setContent(content);
        issueComment.setCreatedBy(user);

        issueCommentRepository.save(issueComment);

    }

    public List<CommentResponse> getComments(Long issueId) {

        return issueCommentRepository.findByIssueIdOrderByCreatedAtAsc(issueId)
                .stream()
                .map(c -> new CommentResponse(
                        c.getId(),
                        c.getContent(),
                        c.getCreatedBy().getUsername(),
                        c.getCreatedAt()
                )).toList();
    }
}
