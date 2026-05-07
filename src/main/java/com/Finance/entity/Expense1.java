package com.Finance.entity;

import javax.persistence.*;
import java.time.LocalDateTime;


@Entity
@Table(name = "expenses")
public class Expense1{

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id")
    private int id;

    @Column(name = "description", nullable = false, length = 255)
    private String description;

    @Column(name = "amount", nullable = false)
    private double amount;

    @Column(name = "category", length = 100)
    private String category;

  
    @Column(name = "created_at", updatable = false)
    private LocalDateTime createdAt;

   
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "user_id", nullable = false)
    private User1 user;

   
    public Expense1() {}

    public Expense1(String description, double amount, String category) {
        this.description = description;
        this.amount = amount;
        this.category = category;
        this.createdAt = LocalDateTime.now(); 
    }

  

    public int getId() { return id; }
    public void setId(int id) { this.id = id; }

    public String getDescription() { return description; }
    public void setDescription(String description) { this.description = description; }

    public double getAmount() { return amount; }
    public void setAmount(double amount) { this.amount = amount; }

    public String getCategory() { return category; }
    public void setCategory(String category) { this.category = category; }

    public LocalDateTime getCreatedAt() { return createdAt; }
    public void setCreatedAt(LocalDateTime createdAt) { this.createdAt = createdAt; }

    public User1 getUser() { return user; }
    public void setUser(User1 user) { this.user = user; }

    @Override
    public String toString() {
        return String.format(
            "  [#%d] %-25s | ₹%8.2f | %-15s | %s",
            id, description, amount, category, createdAt
        );
    }
}