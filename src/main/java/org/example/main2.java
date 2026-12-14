package org.example;

import org.hibernate.*;

import org.hibernate.cfg.Configuration;
import org.hibernate.query.Query;

import java.util.List;
import java.util.Queue;

public class main2 {

     Configuration cfg = new Configuration();
    static void main() {
        SessionFactory sf= new  Configuration()
                .configure().addAnnotatedClass(Expense.class).buildSessionFactory() ;

        Session session=sf.openSession();
        Query<Expense> query =
                session.createQuery(
                        "from Expense where category ='Food'",
                        Expense.class
                );
        List <Expense> Lq=query.list();
         for(Expense expense: Lq) {
             System.out.println(Lq);
         }
    }
}
