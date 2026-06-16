package org.example.employeeRecord;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.cfg.Configuration;

import java.util.List;

public class SearchEmployeeByName {
    public static void main(String[] args) {
        SessionFactory factory = new Configuration()
                .configure()
                .addAnnotatedClass(Employee.class)
                .buildSessionFactory();

        Session session = factory.openSession();
        String empName = "Vedanti";

        List<Employee> employees = session.createQuery("from Employee where name=:n", Employee.class)
                .setParameter("n",empName)
                .list();

        employees.forEach(System.out::println);

        session.close();
        factory.close();
    }
}
