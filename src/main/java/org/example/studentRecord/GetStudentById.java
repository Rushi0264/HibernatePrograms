package org.example.studentRecord;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.cfg.Configuration;

public class GetStudentById {
    public static void main(String[] args) {
        SessionFactory factory = new Configuration()
                .configure()
                .addAnnotatedClass(Student.class)
                .buildSessionFactory();

        Session session = factory.openSession();

        Student s = session.get(Student.class,101);

        if (s != null){
            System.out.println("ID : "+s.getId());
            System.out.println("Name : "+s.getName());
            System.out.println("marks : "+s.getMarks());
        }else {
            System.out.println("Student not found..!");
        }

        session.close();
        factory.close();
    }
}
