package com.example.system_design_practice.splitwise.expense;

import com.example.system_design_practice.splitwise.enums.ExpenseType;
import com.example.system_design_practice.splitwise.model.ExpenseMetaData;
import com.example.system_design_practice.splitwise.split.Split;
import com.example.system_design_practice.splitwise.model.User;

import java.util.List;
import java.util.concurrent.atomic.AtomicInteger;

public abstract class Expense {

    public static final AtomicInteger idGenerator = new AtomicInteger(0);

    public double amount;
    public ExpenseType type;
    public User paidBy;
    public List<Split> splitList;
    public ExpenseMetaData expenseMetaData;

    protected Expense(double amount, User paidBy, List<Split> splitList, ExpenseMetaData expenseMetaData) {
        this.amount = amount;
        this.paidBy = paidBy;
        this.splitList = splitList;
        this.expenseMetaData = expenseMetaData;
        idGenerator.getAndIncrement();
    }




    public abstract boolean validateExpense();
}
