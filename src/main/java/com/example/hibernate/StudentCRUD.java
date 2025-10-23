package com.example.hibernate;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;

import java.util.List;

public class StudentCRUD {
    public static void main(String[] args) {
        // 1️⃣ Create SessionFactory
        SessionFactory factory = new Configuration().configure().buildSessionFactory();

        // 2️⃣ Create (INSERT)
        try (Session session = factory.openSession()) {
            Transaction tx = session.beginTransaction();

            Student s1 = new Student("Om", 85);
            Student s2 = new Student("Ravi", 90);

            session.persist(s1);
            session.persist(s2);

            tx.commit();
            System.out.println("✅ Students inserted successfully");
        }

        // 3️⃣ Read (SELECT)
        try (Session session = factory.openSession()) {
            List<Student> students = session.createQuery("from Student", Student.class).list();
            System.out.println("🎓 All Students:");
            students.forEach(System.out::println);
        }

        // 4️⃣ Update
        try (Session session = factory.openSession()) {
            Transaction tx = session.beginTransaction();

            Student student = session.get(Student.class, 1);
            if (student != null) {
                student.setMarks(95);
                session.update(student);
                System.out.println("✅ Student updated");
            }

            tx.commit();
        }

        // 5️⃣ Delete
        try (Session session = factory.openSession()) {
            Transaction tx = session.beginTransaction();

            Student student = session.get(Student.class, 2);
            if (student != null) {
                session.remove(student);
                System.out.println("✅ Student deleted");
            }

            tx.commit();
        }

        // Close factory
        factory.close();
    }
}

