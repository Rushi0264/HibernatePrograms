package org.example.studentRecord;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.cfg.Configuration;

import java.util.List;

public class SearchStudentByName {
    public static void main(String[] args) {
        SessionFactory factory = new Configuration()
                .configure()
                .addAnnotatedClass(Student.class)
                .buildSessionFactory();

        Session session = factory.openSession();

        String studentName = "Ram";

        List<Student> students = session.createQuery("from Student where name=:n", Student.class)
                .setParameter("n",studentName)
                .list();

        students.forEach(System.out::println);

        session.close();
        factory.close();
    }
}
