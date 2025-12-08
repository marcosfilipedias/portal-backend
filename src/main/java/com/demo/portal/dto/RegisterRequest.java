package com.demo.portal.dto;

import com.demo.portal.enums.UsersRoleEnum;

public class RegisterRequest {
    private String name;
    private String email;
    private String password;
    private UsersRoleEnum role;

    public RegisterRequest() {
    }

    public RegisterRequest(String name, String email, String password, UsersRoleEnum role) {
        this.name = name;
        this.email = email;
        this.password = password;
        this.role = role;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        this.password = password;
    }

    public UsersRoleEnum getRole() {
        return role;
    }

    public void setRole(UsersRoleEnum role) {
        this.role = role;
    }
}
