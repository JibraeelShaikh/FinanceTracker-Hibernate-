package com.Finance.dao;

import com.Finance.config.HibernateUtill;
import com.Finance.entity.User1;
import org.hibernate.Session;
import org.hibernate.Transaction;


public class UserDao {

   
    public User1 saveUser(User1 user) {
        Transaction tx = null;
        try (Session session = HibernateUtill.getSessionFactory().openSession()) {
            tx = session.beginTransaction();     
            session.save(user);                 
            tx.commit();                         
            System.out.println("✅ User saved with ID: " + user.getId());
        } catch (Exception e) {
            if (tx != null) {
                try {
                    tx.rollback();             
                } catch (Exception rollbackEx) {
                    System.err.println("❌ Rollback failed: " + rollbackEx.getMessage());
                }
            }
            System.err.println("❌ Error saving user: " + e.getMessage());
        }
        return user;
    }

   
    public User1 getUserById(int id) {
        try (Session session = HibernateUtill.getSessionFactory().openSession()) {
            return session.get(User1.class, id); 
        } catch (Exception e) {
            System.err.println("❌ Error fetching user: " + e.getMessage());
            return null;
        }
    }
}