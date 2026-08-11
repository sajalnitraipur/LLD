package com.example.system_design_practice.splitwise.model;

import com.example.system_design_practice.splitwise.expense.Expense;

import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;

public class Group {

    public String id;
    public String name;
    public String description;
    public List<Expense> expenseList;
    public List<User> members;

    public Group(String id, String name, String desc){
        this.id = id;
        this.name = name;
        this.description = desc;
        this.expenseList = new CopyOnWriteArrayList<>();
        this.members = new CopyOnWriteArrayList<>();
    }

    public void addMember(User user) {
        if(!members.contains(user)) {
            members.add(user);
        }
    }

    public void addExpense(Expense expense) {
        expenseList.add(expense);
    }

}
