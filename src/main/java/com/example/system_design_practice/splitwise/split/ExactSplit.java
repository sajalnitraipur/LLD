package com.example.system_design_practice.splitwise.split;

import com.example.system_design_practice.splitwise.model.User;

public class ExactSplit extends Split {

    public ExactSplit(User user, double amount) {
        super(user);
        this.amount = amount;
    }
}
