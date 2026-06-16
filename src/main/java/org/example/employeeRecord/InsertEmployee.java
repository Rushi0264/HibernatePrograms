package org.example.employeeRecord;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.cfg.Configuration;

public class InsertEmployee {
    public static void main(String[] args) {
        SessionFactory factory = new Configuration()
                .configure()
                .addAnnotatedClass(Employee.class)
                .buildSessionFactory();

        Session session = factory.openSession();
        session.beginTransaction();

        Employee emp = new Employee();
        emp.setName("Omkar");
        emp.setSalary(78000);

        session.persist(emp);

        session.getTransaction().commit();

        session.close();
        factory.close();
    }
}
