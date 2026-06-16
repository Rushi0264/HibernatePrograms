package org.example.studentRecord;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;

public class UpdateStudent {
    public static void main(String[] args) {
        SessionFactory factory = new Configuration()
                .configure()
                .addAnnotatedClass(Student.class)
                .buildSessionFactory();

        Session session = factory.openSession();

        Transaction tx = session.beginTransaction();

        Student s = session.get(Student.class,101);

        if (s!=null){
            s.setMarks(95);
            session.merge(s);
        }else {
            System.out.println("Student not found");
        }

        tx.commit();

        System.out.println("Updated Successfully");

        session.close();
        factory.close();
    }
}
