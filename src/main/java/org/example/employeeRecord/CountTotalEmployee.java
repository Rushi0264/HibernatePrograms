package org.example.employeeRecord;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.cfg.Configuration;
import org.hibernate.query.Query;

public class CountTotalEmployee {
    public static void main(String[] args) {
        SessionFactory factory = new Configuration()
                .configure()
                .addAnnotatedClass(Employee.class)
                .buildSessionFactory();

        Session session = factory.openSession();

        Query<Long> query = session.createQuery("select count(e) from Employee e", Long.class);

        Long count = query.uniqueResult();
        System.out.println("Total Employees : "+count);

        session.close();
        factory.close();
    }
}
