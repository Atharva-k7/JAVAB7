package org.example;

import org.hibernate.*;

import org.hibernate.cfg.Configuration;

import java.time.LocalDate;

public class main3_1 {
    static void main() {
        SessionFactory sf= new Configuration()
                .configure()
                .addAnnotatedClass(Expense.class)
                .addAnnotatedClass(users.class)
                .buildSessionFactory();

        Session session =sf.openSession();
        Expense e=session.get(Expense.class,0L);

        users u=session.get(users.class,1l);
        e.setUser(u);


//
//        Expense e=new Expense();
//        e.setAmount(700);
//        e.setCategory("fuel");
//        e.setTitle("cng");
//        e.setExpense_date(LocalDate.now());

        Transaction tx= session.beginTransaction();

        tx.commit();
        session.persist(e);

        session.close();
    }
}
