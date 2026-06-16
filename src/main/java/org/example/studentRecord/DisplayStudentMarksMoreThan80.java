package org.example.studentRecord;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.cfg.Configuration;

import java.util.List;

public class DisplayStudentMarksMoreThan80 {
    public static void main(String[] args) {
        SessionFactory factory = new Configuration()
                .configure()
                .addAnnotatedClass(Student.class)
                .buildSessionFactory();

        Session session = factory.openSession();

        List<Student> student = session.createQuery("from Student where marks > 80", Student.class).list();
        for (Student s : student){
            System.out.println(s.getId()+" "+
                                s.getName()+" "+
                                s.getMarks()
            );
        }
        session.close();
        factory.close();
    }
}
