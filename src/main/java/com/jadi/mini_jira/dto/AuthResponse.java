package com.jadi.mini_jira.dto;

public class AuthResponse {

    private String token;

    private String type = "Bearer ";

    public AuthResponse(String token) {
        this.token = token;
    }

    public String getType() {
        return type;
    }

    public String getToken() {
        return token;
    }
}
