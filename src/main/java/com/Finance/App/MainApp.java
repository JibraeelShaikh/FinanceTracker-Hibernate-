package com.Finance.App;

import com.Finance.config.HibernateUtill;
import com.Finance.dao.ExpenseDao;
import com.Finance.dao.UserDao;
import com.Finance.dto.UserExpenseSummaryDto;
import com.Finance.entity.Expense1;
import com.Finance.entity.User1;


import java.util.List;
import java.util.Scanner;


public class MainApp {

    private static final UserDao userDAO = new UserDao();
    private static final ExpenseDao expenseDAO = new ExpenseDao();
    private static final Scanner scanner = new Scanner(System.in);

    public static void main(String[] args) {
        System.out.println("╔══════════════════════════════════════════╗");
        System.out.println("      💰 Personal Finance Tracker           ");
        System.out.println("╚══════════════════════════════════════════╝");
        System.out.println("  Initializing Hibernate + MySQL...\n");

       
        HibernateUtill.getSessionFactory();

        boolean running = true;
        while (running) {
            printMenu();
            int choice = readInt("Enter your choice: ");
            switch (choice) {
                case 1:
                    registerUser();
                    break;
                case 2:
                    addExpense();
                    break;
                case 3:
                    viewExpenses();
                    break;
                case 4:
                    viewSummary();
                    break;
                case 5:
                    running = false;
                    System.out.println("\n Goodbye! Shutting down...");
                    break;
                default:
                    System.out.println("Invalid choice. Try again.\n");
            }
        } 

       
        HibernateUtill.shutdown();
        scanner.close();

    } 

    private static void printMenu() {
        System.out.println("\n┌─────────────────────────────┐");
        System.out.println("│         MAIN MENU           │");
        System.out.println("├─────────────────────────────┤");
        System.out.println("│  1. Register New User       │");
        System.out.println("│  2. Add Expense             │");
        System.out.println("│  3. View Expenses by User   │");
        System.out.println("│  4. View Spending Summary   │");
        System.out.println("│  5. Exit                    │");
        System.out.println("└─────────────────────────────┘");
    }

    // ─── Feature 1: Register User ────────────────────────────────────────────────

    private static void registerUser() {
        System.out.println("\n── Register New User ──");
        System.out.print("Enter user name: ");
        String name = scanner.nextLine().trim();

        if (name.isEmpty()) {
            System.out.println("⚠️  Name cannot be empty.");
            return;
        }

       
        User1 user = new User1(name);
        userDAO.saveUser(user);
        System.out.println("🎉 Registered: " + user);
    }

  

    private static void addExpense() {
        System.out.println("\n── Add New Expense ──");
        int userId = readInt("Enter User ID: ");

       
        User1 user = userDAO.getUserById(userId);
        if (user == null) {
            System.out.println("❌ No user found with ID: " + userId);
            return;
        }

        System.out.print("Description : ");
        String desc = scanner.nextLine().trim();

        double amount = readDouble("Amount (₹)  : ");

        System.out.print("Category    : ");
        String category = scanner.nextLine().trim();

       
        Expense1 expense = new Expense1(desc, amount, category);

        
        expenseDAO.saveExpense(expense, userId);
        System.out.println("💾 Expense added: " + expense);
    }

    
    private static void viewExpenses() {
        System.out.println("\n── View Expenses ──");
        int userId = readInt("Enter User ID: ");

        User1 user = userDAO.getUserById(userId);
        if (user == null) {
            System.out.println("❌ No user found with ID: " + userId);
            return;
        }

        List<Expense1> expenses = expenseDAO.getExpensesByUserId(userId);

        if (expenses.isEmpty()) {
            System.out.println("📭 No expenses found for user: " + user.getName());
            return;
        }

        System.out.println("\n📋 Expenses for: " + user.getName());
        System.out.println("─".repeat(70));
        System.out.printf("  %-4s %-25s %10s  %-15s  %s%n",
                "ID", "Description", "Amount", "Category", "Date");
        System.out.println("─".repeat(70));
        expenses.forEach(System.out::println);
        System.out.println("─".repeat(70));
    }

    

    private static void viewSummary() {
        System.out.println("\n── Spending Summary ──");
        int userId = readInt("Enter User ID: ");

        
        UserExpenseSummaryDto summary = expenseDAO.getUserSummary(userId);

        if (summary == null) {
            System.out.println("📭 No expense data found for User ID: " + userId);
            return;
        }

        System.out.println("\n" + summary);
    }

   

    private static int readInt(String prompt) {
        while (true) {
            System.out.print(prompt);
            try {
                int val = Integer.parseInt(scanner.nextLine().trim());
                return val;
            } catch (NumberFormatException e) {
                System.out.println("⚠️  Please enter a valid integer.");
            }
        }
    }

    private static double readDouble(String prompt) {
        while (true) {
            System.out.print(prompt);
            try {
                return Double.parseDouble(scanner.nextLine().trim());
            } catch (NumberFormatException e) {
                System.out.println("⚠️  Please enter a valid number.");
            }
        }
    }
}