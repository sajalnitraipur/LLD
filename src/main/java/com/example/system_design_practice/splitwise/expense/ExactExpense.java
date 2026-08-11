package com.example.system_design_practice.splitwise.expense;

import com.example.system_design_practice.splitwise.enums.ExpenseType;
import com.example.system_design_practice.splitwise.model.*;
import com.example.system_design_practice.splitwise.split.ExactSplit;
import com.example.system_design_practice.splitwise.split.Split;

import java.util.List;

public class ExactExpense extends Expense {

    public ExactExpense(double amount, User paidBy, List<Split> splitList, ExpenseMetaData expenseMetaData) {
        super(amount, paidBy, splitList, expenseMetaData);
        this.type = ExpenseType.EXACT;
    }

    @Override
    public boolean validateExpense() {
        double sum = 0.0;

        for(Split split : splitList) {
            if(!(split instanceof ExactSplit)) {
                return false;
            }
            sum += split.amount;
        }

        return (amount - sum < 000.1);

    }
}
