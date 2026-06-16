package org.example.studentRecord;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.cfg.Configuration;

public class InsertStudent {
    public static void main(String[] args) {

        SessionFactory factory = new Configuration()
                .configure("hibernate.cfg.xml")
                .addAnnotatedClass(Student.class)
                .buildSessionFactory();

        Session session = factory.openSession();

        Student s = new Student(105, "Anuj", 65);
        session.beginTransaction();
        session.persist(s);
        session.getTransaction().commit();

        System.out.println("Student Inserted");

        session.close();
        factory.close();
    }
}
