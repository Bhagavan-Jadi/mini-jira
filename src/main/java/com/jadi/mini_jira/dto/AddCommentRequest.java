package com.jadi.mini_jira.dto;

import jakarta.validation.constraints.NotBlank;

public class AddCommentRequest {

    @NotBlank
    private String content;

    public String getContent() {
        return content;
    }

    public void setContent(String content) {
        this.content = content;
    }
}
