package com.jadi.mini_jira.controller;

import com.jadi.mini_jira.dto.AddCommentRequest;
import com.jadi.mini_jira.dto.CommentResponse;
import com.jadi.mini_jira.service.IssueCommentService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/issues/{issueId}/comments")
public class IssueCommentController {

    private final IssueCommentService commentService;

    public IssueCommentController(IssueCommentService commentService) {
        this.commentService = commentService;
    }

    @PostMapping
    public ResponseEntity<String> addComment(@PathVariable Long issueId,
                                             @Valid @RequestBody AddCommentRequest request) {

        commentService.addComment(issueId,request.getContent());

        return ResponseEntity.status(HttpStatus.CREATED).body("Comment Added");
    }

    @GetMapping
    public ResponseEntity<List<CommentResponse>> getComments(@PathVariable Long issueId) {

        return ResponseEntity.ok(commentService.getComments(issueId));
    }
}
