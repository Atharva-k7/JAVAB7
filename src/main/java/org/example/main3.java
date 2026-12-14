package org.example;

import org.hibernate.*;

import org.hibernate.cfg.Configuration;

public class main3 {
    static void main() {
        SessionFactory sf= new Configuration()
                .configure()
                .addAnnotatedClass(Expense.class)
                .addAnnotatedClass(users.class)
                .buildSessionFactory();

        Session session =sf.openSession();

        users u=new users();
        u.setName("Atharva kadam");
        u.setPhone_no(Long.parseLong("7722044049"));

        Expense e=new Expense();

        e.setUser(u);
        Transaction tx= session.beginTransaction();
        session.persist(u);
        tx.commit();


        session.close();
    }
}
