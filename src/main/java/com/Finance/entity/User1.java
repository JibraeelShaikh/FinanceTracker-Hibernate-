package com.Finance.entity;

import javax.persistence.*;
import java.util.ArrayList;
import java.util.List;


@Entity
@Table(name = "users") // 'user' is a reserved word in MySQL — use 'users'
public class User1 {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY) // AUTO_INCREMENT in MySQL
    @Column(name = "id")
    private int id;

    @Column(name = "name", nullable = false, length = 100)
    private String name;

   
    @OneToMany(
        mappedBy = "user",
        cascade = CascadeType.ALL,
        fetch = FetchType.LAZY,
        orphanRemoval = true
    )
    private List<Expense1> expenses = new ArrayList<>();



    public User1() {}

    public User1(String name) {
        this.name = name;
    }


    public int getId() { return id; }
    public void setId(int id) { this.id = id; }

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public List<Expense1> getExpenses() { return expenses; }
    public void setExpenses(List<Expense1> expenses) { this.expenses = expenses; }

   
    public void addExpense(Expense1 expense) {
        expenses.add(expense);
        expense.setUser(this); 
    }

    @Override
    public String toString() {
        return "User{id=" + id + ", name='" + name + "'}";
    }
}