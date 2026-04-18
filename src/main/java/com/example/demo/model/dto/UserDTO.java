package com.example.demo.model.dto;

import lombok.Getter;

@Getter
public class UserDTO {
    // getter/setter
    private String username;
    private String password;

    public void setUsername(String username) { this.username = username; }

    public void setPassword(String password) { this.password = password; }
}