package com.harborflow_auth_service.dto;

public class loginresponse {

    private String token;

    public loginresponse() {
    }

    public loginresponse(String token) {
        this.token = token;
    }

    public String getToken() {
        return token;
    }

    public void setToken(String token) {
        this.token = token;
    }
}