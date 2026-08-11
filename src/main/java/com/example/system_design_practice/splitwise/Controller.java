package com.example.system_design_practice.splitwise;

import com.example.system_design_practice.splitwise.enums.ExpenseType;
import com.example.system_design_practice.splitwise.expense.EqualExpense;
import com.example.system_design_practice.splitwise.expense.Expense;
import com.example.system_design_practice.splitwise.model.ExpenseMetaData;
import com.example.system_design_practice.splitwise.model.Group;
import com.example.system_design_practice.splitwise.model.User;
import com.example.system_design_practice.splitwise.service.GroupService;
import com.example.system_design_practice.splitwise.service.SplitService;
import com.example.system_design_practice.splitwise.service.UserService;
import com.example.system_design_practice.splitwise.split.EqualSplit;
import com.example.system_design_practice.splitwise.split.Split;

import java.util.ArrayList;
import java.util.List;

public class Controller {

    public static void main(String[] args) {



        SplitService service = new SplitService(new UserService(), new GroupService());

        User user1 = new User("1", "sajal", "sajal.nitraipur@gmail.com");
        User user2 = new User("2", "Ujjawal", "ujjawal.nitraipur@gmail.com");

        service.addUser(user1);
        service.addUser(user2);


        service.addGroup(new Group("1", "goa trip", "goa expense"));

        service.addMember("1", user1);
        service.addMember("1", user2);

        Split split = new EqualSplit(user1);
        Split split2 = new EqualSplit(user2);
        List<Split> splitList = new ArrayList<>();
        splitList.add(split);
        splitList.add(split2);


        try {
            service.addExpense("1", ExpenseType.EQUAL, 200.0, user2, splitList,
                    new ExpenseMetaData(null, null, "goa"));

        } catch (IllegalAccessException e) {
            throw new RuntimeException(e);
        }

        service.showBalance();
    }
}
