package com.example.system_design_practice.splitwise.service;

import com.example.system_design_practice.splitwise.expense.Expense;
import com.example.system_design_practice.splitwise.model.Group;
import com.example.system_design_practice.splitwise.model.User;
import com.example.system_design_practice.splitwise.split.Split;

import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

public class GroupService {

    Map<String , Group> groupMap;

    public GroupService() {
        this.groupMap = new ConcurrentHashMap<>();
    }

    public void addGroupExpense(String groupId, Expense expense) throws IllegalAccessException {

        Group group = groupMap.get(groupId);

        if(group == null){
            throw new IllegalAccessException("Group not found");
        }

        List<Split> splitList = expense.splitList;
        for(Split split : splitList) {
            if(!group.members.contains(split.user)) {
                throw new IllegalAccessException("Member not in group ");
            }
        }
        group.addExpense(expense);

    }

    public void addUserToGroup(User user, String groupId) {
        Group group = groupMap.get(groupId);
        group.members.add(user);
    }

    public void addGroup(Group group){
        this.groupMap.put(group.id, group);
    }
}
