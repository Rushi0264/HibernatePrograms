package org.example.studentRecord;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.cfg.Configuration;
import java.util.List;

public class DisplayAllStudents {
    public static void main(String[] args) {
        SessionFactory factory = new Configuration()
                .configure()
                .addAnnotatedClass(Student.class)
                .buildSessionFactory();

        Session session = factory.openSession();

        List<Student> students =
                session.createQuery("from Student", Student.class)
                        .getResultList();

        for (Student s : students) {
            System.out.println(
                    s.getId()+" "+
                    s.getName()+" "+
                    s.getMarks()
            );
        }

        session.close();
        factory.close();
    }
}
