package com.example.system_design_practice.splitwise.service;

import com.example.system_design_practice.splitwise.enums.ExpenseType;
import com.example.system_design_practice.splitwise.expense.Expense;
import com.example.system_design_practice.splitwise.factory.ExpenseFactory;
import com.example.system_design_practice.splitwise.model.ExpenseMetaData;
import com.example.system_design_practice.splitwise.model.Group;
import com.example.system_design_practice.splitwise.model.User;
import com.example.system_design_practice.splitwise.split.Split;

import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

public class SplitService {


    private final UserService userService;
    private final GroupService groupService;
    private Map<String, Map<String, Double>> globalBalanceSheet;

    public SplitService(UserService userService, GroupService groupService) {
        this.userService = userService;
        this.groupService = groupService;
        this.globalBalanceSheet = new ConcurrentHashMap<>();
    }

    public void addUser(User user){
        userService.addUsers(user);
        globalBalanceSheet.put(user.id, new ConcurrentHashMap<>());
    }

    public void addGroup(Group group) {
        groupService.addGroup(group);
    }

    public void addMember(String groupId, User user) {
        groupService.addUserToGroup(user, groupId);
    }


    public void addExpense(String groupId, ExpenseType expenseType, Double amount, User paidBy,
                           List<Split> splitList , ExpenseMetaData metaData)
            throws IllegalAccessException {

        Expense expense1 = ExpenseFactory.createExpense(expenseType, amount, paidBy,
                splitList, metaData);

        if (!expense1.validateExpense()) {
            System.out.println("Invalid expense splits provided for: " + metaData.reason);
            return;
        }


        if(groupId != null){
            groupService.addGroupExpense(groupId, expense1);
        }

        List<Split> splitList1 = expense1.splitList;

        for(Split split : splitList1) {

            String paidFor = split.user.id;
            String paidBy1 = expense1.paidBy.id;
            if(!paidFor.equals(paidBy1)) {

                double oweAmount = split.amount;

                globalBalanceSheet.get(paidBy1).compute(paidFor, (k, v) -> (v == null ? 0 : v) + oweAmount);
                globalBalanceSheet.get(paidFor).compute(paidBy1, (k, v) -> (v == null ? 0 : v) - oweAmount);
            }
        }

        System.out.println("Successfully added expense: " + expense1.expenseMetaData.reason);
    }


    public void showBalance() {

        for(Map.Entry<String, Map<String, Double>> allBalance : globalBalanceSheet.entrySet()) {

            for(Map.Entry<String, Double> userBalance : allBalance.getValue().entrySet()) {


                    printBalance(allBalance.getKey(), userBalance.getKey(), userBalance.getValue());

            }
        }
    }

    private void printBalance(String user1Id, String user2Id, Double oweAmount) {

        User user1 = userService.getUser(user1Id);
        User user2 = userService.getUser(user2Id);

        System.out.println(user2.name + " owes " + user1.name + ": $" + oweAmount);

    }


}
