package org.example.employeeRecord;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.cfg.Configuration;

import java.util.List;

public class SortEmployeeBySalary {
    public static void main(String[] args) {
        SessionFactory factory = new Configuration()
                .configure()
                .addAnnotatedClass(Employee.class)
                .buildSessionFactory();

        Session session = factory.openSession();
        List<Employee> employees = session.createQuery("from Employee order by salary desc", Employee.class).list();

        for (Employee e : employees){
            System.out.println(e.getId()+" "+
                        e.getName()+" "+
                        e.getSalary()
            );
        }

        session.close();
        factory.close();
    }
}
