package org.example;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;

import java.time.LocalDate;

public class Main {


    Configuration cfg = new Configuration();
    public static void main(String[] args) {

        SessionFactory sf =
                new Configuration()
                        .configure()
                        .addAnnotatedClass(Expense.class)
                        .buildSessionFactory();

        Session session = sf.openSession();

        Expense expense1 = new Expense();

        expense1.setTitle("facewash");
        expense1.setAmount(190);
        expense1.setCategory("skincare");
        expense1.setExpense_date(LocalDate.now());

        Transaction tx = session.beginTransaction();

        session.persist(expense1);

        tx.commit();

        session.close();
        sf.close();

        System.out.println("Expense Saved!");
    }




}