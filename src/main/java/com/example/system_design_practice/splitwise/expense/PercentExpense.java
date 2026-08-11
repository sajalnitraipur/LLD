package com.example.system_design_practice.splitwise.expense;

import com.example.system_design_practice.splitwise.enums.ExpenseType;
import com.example.system_design_practice.splitwise.model.ExpenseMetaData;
import com.example.system_design_practice.splitwise.model.User;
import com.example.system_design_practice.splitwise.split.EqualSplit;
import com.example.system_design_practice.splitwise.split.Split;

import java.util.List;

public class PercentExpense extends Expense {
    public PercentExpense(double amount, User paidBy, List<Split> splitList, ExpenseMetaData expenseMetaData) {
        super(amount, paidBy, splitList, expenseMetaData);
        this.type = ExpenseType.PERCENT;
    }

    @Override
    public boolean validateExpense() {
        double percentage = 0.0;

        for(Split split : splitList) {
            if(!(split instanceof EqualSplit)) {
                return false;
            }
            percentage += split.amount;
        }

        return (Math.abs(100.0 - percentage) < 000.1);

    }
}
