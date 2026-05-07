package com.Finance.dto;


public class UserExpenseSummaryDto {

    private String userName;
    private double totalAmount;
    private long expenseCount;

    

    public UserExpenseSummaryDto(String userName, double totalAmount, long expenseCount) {
        this.userName = userName;
        this.totalAmount = totalAmount;
        this.expenseCount = expenseCount;
    }

  

    public String getUserName() { return userName; }
    public double getTotalAmount() { return totalAmount; }
    public long getExpenseCount() { return expenseCount; }

    
    @Override
    public String toString() {
        return String.format(
            "╔══════════════════════════════════╗\n" +
            "  User        : %s\n" +
            "  Total Spent : ₹%.2f\n" +
            "  # Expenses  : %d\n" +
            "╚══════════════════════════════════╝",
            userName, totalAmount, expenseCount
        );
    }
}