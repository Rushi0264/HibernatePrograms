package org.example.studentRecord;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.cfg.Configuration;

import java.util.List;

public class SearchStudentsBetweenMarksRange {
    public static void main(String[] args) {
        SessionFactory factory = new Configuration()
                .configure()
                .addAnnotatedClass(Student.class)
                .buildSessionFactory();

        Session session = factory.openSession();

        List<Student> students = session.createQuery(
                "from Student where marks between :min and :max",
                Student.class)
                .setParameter("min",70.0)
                .setParameter("max",90.0)
                .list();

        students.forEach(System.out::println);

        session.close();
        factory.close();
    }
}
