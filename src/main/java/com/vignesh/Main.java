package com.vignesh;

import org.hibernate.Session;
import org.hibernate.SessionFactory;

import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {

        Alien a1 = new Alien();
        a1.setAid(103);
        a1.setAname("Timber");
        a1.setTech("Cloud");

//        Configuration config = new Configuration();
//        config.addAnnotatedClass(com.vignesh.Alien.class);
//        config.configure("hibernate.cfg.xml");
        SessionFactory factory = new Configuration()
                .addAnnotatedClass(com.vignesh.Alien.class)
                .configure()
                .buildSessionFactory();
        Session session = factory.openSession();
        Transaction transaction = session.beginTransaction();
        session.merge(a1);
//        Alien a1 = session.find(Alien.class, 102);
        transaction.commit();
//        System.out.println(a1);
        session.close();
        factory.close();
    }
}