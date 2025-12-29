package com.kodnext.firstHibernet;
import java.util.Scanner;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;

/**
 * Hello world!
 */
public class App {
    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);
        System.out.println("Enter sudent name, marks, email");
        Student s1 = new Student(scan.next(), scan.nextInt(), scan.next());
        
        
        //  hibernate 7 steps
        // step 1 load the configuration file
        Configuration configuration = new Configuration();
        configuration.configure("hibernate.cfg.xml");
        
        // step 2 create session factory
        SessionFactory factory = configuration.buildSessionFactory();
        
        //step 3 open session
        Session session = factory.openSession();
        
        // step 4 begin transaction
        Transaction transaction = session.beginTransaction();
        // step 5 perform operations
        session.persist(s1);
        //step 6 commit 
        transaction.commit();
        // step 7 close session, store 
        session.close();
        
        factory.close();
        
    }
}
