package com.example.system_design_practice.splitwise.factory;

import com.example.system_design_practice.splitwise.enums.ExpenseType;
import com.example.system_design_practice.splitwise.expense.EqualExpense;
import com.example.system_design_practice.splitwise.expense.ExactExpense;
import com.example.system_design_practice.splitwise.expense.Expense;
import com.example.system_design_practice.splitwise.expense.PercentExpense;
import com.example.system_design_practice.splitwise.model.*;
import com.example.system_design_practice.splitwise.split.PercentSplit;
import com.example.system_design_practice.splitwise.split.Split;

import java.util.List;

public class ExpenseFactory {

    public static Expense createExpense(ExpenseType expenseType, double amount, User paidBy, List<Split> splitList,
                                        ExpenseMetaData expenseMetaData) {

        switch (expenseType){

            case EQUAL -> {

                int size = splitList.size();

                for(Split split : splitList) {
                    split.amount = ((double)Math.round(amount * 100)/ size)/ 100;
                }

                splitList.getFirst().amount += (amount - (splitList.getFirst().amount * size));
                return new EqualExpense(amount, paidBy, splitList, expenseMetaData);

            }
            case EXACT -> {

                return new ExactExpense(amount, paidBy, splitList, expenseMetaData);

            }
            case PERCENT -> {

                for(Split split : splitList) {

                    PercentSplit percentSplit = (PercentSplit) split;

                    percentSplit.amount = (amount * percentSplit.percent)/100;
                }
                return new PercentExpense(amount, paidBy, splitList, expenseMetaData);

            }
            default ->{
                throw new RuntimeException("No expense type found");
            }
        }
    }
}
