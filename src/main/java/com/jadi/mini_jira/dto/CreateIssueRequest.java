package com.jadi.mini_jira.dto;

import com.jadi.mini_jira.enums.IssueType;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

public class CreateIssueRequest {

    @NotBlank(message = "Title can not be null")
    private String title;

    private String description;

    @NotNull(message = "type can not be null")
    private IssueType type;

    @NotNull(message = "project id can not be null")
    private Long projectId;

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public IssueType getType() {
        return type;
    }

    public void setType(IssueType type) {
        this.type = type;
    }

    public Long getProjectId() {
        return projectId;
    }

    public void setProjectId(Long projectId) {
        this.projectId = projectId;
    }
}
