package com.jadi.mini_jira.controller;

import com.jadi.mini_jira.dto.AssignIssueRequest;
import com.jadi.mini_jira.dto.CreateIssueRequest;
import com.jadi.mini_jira.dto.IssueResponse;
import com.jadi.mini_jira.enums.IssueStatus;
import com.jadi.mini_jira.repository.IssueRepository;
import com.jadi.mini_jira.service.IssueService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/issues")
public class IssueController {

    private final IssueService issueService;

    public IssueController(IssueRepository issueRepository, IssueService issueService) {
        this.issueService = issueService;
    }

    @PreAuthorize("hasAnyAuthority('ROLE_ADMIN','ROLE_MANAGER')")
    @PostMapping
    public ResponseEntity<?> create(@Valid  @RequestBody CreateIssueRequest request) {

        issueService.createIssue(request);

        return ResponseEntity.status(HttpStatus.CREATED).body("Issue Created successfully");
    }

    @PreAuthorize("hasAnyAuthority('ROLE_ADMIN','ROLE_MANAGER')")
    @PutMapping("/{id}/assign")
    public ResponseEntity<?> assign(@PathVariable Long id, @Valid @RequestBody AssignIssueRequest request) {

        issueService.assignIssue(id, request.getUserId());

        return ResponseEntity.ok("Issue assigned to User Successfully " + request.getUserId());
    }

    @PutMapping("/{id}/status")
    public ResponseEntity<?> updateStatus(@PathVariable Long id, @RequestParam IssueStatus status) {

        issueService.updateStatus(id,status);

        return ResponseEntity.ok("Issue Status updated Successfully");
    }


    @GetMapping("/project/{projectId}")
    public ResponseEntity<List<IssueResponse>> getByProject(@PathVariable Long projectId) {

        return ResponseEntity.ok(issueService.getIssuesByProject(projectId));

    }

    @GetMapping("/me")
    public ResponseEntity<List<IssueResponse>> getMyIssues() {

        return ResponseEntity.ok(issueService.getMyIssues());
    }
}
