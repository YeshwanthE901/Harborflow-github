package com.harborflow_auth_service.dto;

public class loginrequest {

    private String username;
    private String password;

    public loginrequest() {
    }

    public loginrequest(String username, String password) {
        this.username = username;
        this.password = password;
    }

    public String getUsername() {
        return username;
    }

    public void setUsername(String username) {
        this.username = username;
    }

    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        this.password = password;
    }
}