package com.example.system_design_practice.splitwise.service;

import com.example.system_design_practice.splitwise.model.User;

import javax.swing.*;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;

public class UserService {

    public List<User> users;

    public UserService(){
        this.users = new CopyOnWriteArrayList<>();
    }


    public void addUsers(User user){
        this.users.add(user);
    }

    public User getUser(String userId) {
        return users.stream().filter(u -> u.id.equals(userId)).findFirst().orElse(null);
    }
}
