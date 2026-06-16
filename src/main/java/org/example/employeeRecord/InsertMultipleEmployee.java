package org.example.employeeRecord;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.cfg.Configuration;

public class InsertMultipleEmployee
{
    public static void main(String[] args) {
        SessionFactory factory = new Configuration()
                .configure()
                .addAnnotatedClass(Employee.class)
                .buildSessionFactory();

        Session session = factory.openSession();
        session.beginTransaction();

        session.persist(new Employee("Anuj",90000));
        session.persist(new Employee("Anil",98000));
        session.persist(new Employee("Raju",70000));
        session.persist(new Employee("Vedanti",56000));
        session.persist(new Employee("Anushka",99000));
        session.persist(new Employee("Komal",85000));

        session.getTransaction().commit();

        System.out.println("Multiple record inserted");

        session.close();
        factory.close();
    }
}
