package com.example.system_design_practice.splitwise.split;

import com.example.system_design_practice.splitwise.model.User;

public abstract class Split {

    public User user;
    public double amount;

    public Split(User user){
        this.user = user;
    }

}
