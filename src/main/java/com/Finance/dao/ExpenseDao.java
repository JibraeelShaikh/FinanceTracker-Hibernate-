package com.Finance.dao;

import com.Finance.config.HibernateUtill;
import com.Finance.dto.UserExpenseSummaryDto;
import com.Finance.entity.Expense1;
import com.Finance.entity.User1;
import org.hibernate.Session;
import org.hibernate.Transaction;
import java.util.Collections;
import java.util.List;

public class ExpenseDao {

    public Expense1 saveExpense(Expense1 expense, int userId) {
        Transaction tx = null;
        try (Session session = HibernateUtill.getSessionFactory().openSession()) {
            tx = session.beginTransaction();

            User1 user = session.get(User1.class, userId);
            if (user == null) {
                System.err.println("❌ No user found with ID: " + userId);
                return null;
            }

            expense.setUser(user);
            session.save(expense);
            tx.commit();
            System.out.println("✅ Expense saved with ID: " + expense.getId());

        } catch (Exception e) {
            if (tx != null) tx.rollback();
            System.err.println("❌ Error saving expense: " + e.getMessage());
        }
        return expense;
    }

    public List<Expense1> getExpensesByUserId(int userId) {
        try (Session session = HibernateUtill.getSessionFactory().openSession()) {
            return session.createQuery(
                    // ✅ Fixed — "Expense1" matches your actual class name
                    "FROM Expense1 e WHERE e.user.id = :uid ORDER BY e.createdAt DESC",
                    Expense1.class)
                .setParameter("uid", userId)
                .getResultList();
        } catch (Exception e) {
            System.err.println("❌ Error fetching expenses: " + e.getMessage());
            return Collections.emptyList();
        }
    }

    public UserExpenseSummaryDto getUserSummary(int userId) {
        try (Session session = HibernateUtill.getSessionFactory().openSession()) {
            return session.createQuery(
                  
                    "SELECT new com.Finance.dto.UserExpenseSummaryDto(" +
                    "  u.name, SUM(e.amount), COUNT(e.id)" +
                    ") " +
                    "FROM Expense1 e JOIN e.user u " +
                    "WHERE u.id = :uid " +
                    "GROUP BY u.name",
                    UserExpenseSummaryDto.class)
                .setParameter("uid", userId)
                .uniqueResult();
        } catch (Exception e) {
            System.err.println("❌ Error building summary: " + e.getMessage());
            return null;
        }
    }
}