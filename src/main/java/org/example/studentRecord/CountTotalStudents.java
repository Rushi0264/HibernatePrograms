package org.example.studentRecord;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.query.Query;
import org.hibernate.cfg.Configuration;


public class CountTotalStudents {
    public static void main(String[] args) {
        SessionFactory factory = new Configuration()
                .configure()
                .addAnnotatedClass(Student.class)
                .buildSessionFactory();

        Session session = factory.openSession();

        Query<Long> query = session.createQuery("select count(s) from Student s", Long.class);

        Long count = query.uniqueResult();
        System.out.println("Total students : "+count);

        session.close();
        factory.close();
    }
}
