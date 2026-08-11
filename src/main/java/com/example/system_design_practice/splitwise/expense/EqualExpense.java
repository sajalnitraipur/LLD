package com.example.system_design_practice.splitwise.expense;

import com.example.system_design_practice.splitwise.enums.ExpenseType;
import com.example.system_design_practice.splitwise.model.ExpenseMetaData;
import com.example.system_design_practice.splitwise.split.Split;
import com.example.system_design_practice.splitwise.model.User;
import com.example.system_design_practice.splitwise.split.EqualSplit;

import java.util.List;

public class EqualExpense extends Expense {
    public EqualExpense(double amount, User paidBy, List<Split> splitList, ExpenseMetaData expenseMetaData) {
        super(amount, paidBy, splitList, expenseMetaData);
        this.type = ExpenseType.EQUAL;
    }

    @Override
    public boolean validateExpense() {

        double sum = 0;

        for(Split split : splitList) {
            if(!(split instanceof EqualSplit)) {
                return false;
            }
            sum += split.amount;
        }

        return (amount - sum < 000.1);

    }
}
