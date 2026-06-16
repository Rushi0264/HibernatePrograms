package org.example.studentRecord;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.cfg.Configuration;

public class InsertMultipleStudent {
    public static void main(String[] args) {
        SessionFactory factory = new Configuration()
                .configure()
                .addAnnotatedClass(Student.class)
                .buildSessionFactory();

        Session session = factory.openSession();
        session.beginTransaction();

        session.persist(new Student(106,"Ram",80));
        session.persist(new Student(107,"Sham",85));
        session.persist(new Student(108,"Amit",65));
        session.persist(new Student(109,"Neha",78));
        session.persist(new Student(110,"Anushka",89));

        session.getTransaction().commit();
        System.out.println("Multiple record inserted");

        session.close();
        factory.close();
    }
}
