package org.example.studentRecord;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.cfg.Configuration;

public class DeleteStudentRecord {
    public static void main(String[] args) {
        SessionFactory factory = new Configuration()
                .configure()
                .addAnnotatedClass(Student.class)
                .buildSessionFactory();

        Session session = factory.openSession();
        session.beginTransaction();

        Student s = session.get(Student.class,102);

        if (s != null){
            session.remove(s);
        }
        session.getTransaction().commit();

        System.out.println("Student deleted");

        session.close();
        factory.close();

    }
}
