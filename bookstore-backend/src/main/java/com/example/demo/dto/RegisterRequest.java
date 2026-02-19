package com.example.demo.dto;

import com.example.demo.entity.Role;

public class RegisterRequest {

    private String name;
    private String email;
    private String password;
    private Role role;   // 🔥 CHANGE HERE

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

    public Role getRole() {      // 🔥 enum return
        return role;
    }

    public void setRole(Role role) {
        this.role = role;
    }
}
