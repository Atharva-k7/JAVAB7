package org.example;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;

import java.time.LocalDate;

public class Main {

    Configuration sf = new Configuration();

    public static void main(String[] args) {

        SessionFactory sf =
                new Configuration()
                        .configure()
                        .addAnnotatedClass(Expense.class)
                        .buildSessionFactory();

        Session session = sf.openSession();

        Expense expense = new Expense();

        expense.setTitle("Biryani");
        expense.setAmount(250);
        expense.setCategory("Food");
        expense.setExpense_date(LocalDate.now());

        Transaction tx = session.beginTransaction();

        session.persist(expense);

        tx.commit();

        session.close();
        sf.close();

        System.out.println("Expense Saved!");
    }




}