package com.example.system_design_practice.splitwise.split;

import com.example.system_design_practice.splitwise.model.User;

public class PercentSplit extends Split {

    public double percent;
    public PercentSplit(User user, double percent) {
        super(user);
        this.percent = percent;
    }


}
