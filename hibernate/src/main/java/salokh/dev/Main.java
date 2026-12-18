package salokh.dev;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;

import java.util.List;

public class Main {
    static void main(String[] args) {
        AnnotationConfigApplicationContext context = new AnnotationConfigApplicationContext("salokh.dev");

        SessionFactory sessionFactory = context.getBean(SessionFactory.class);
        Session session = sessionFactory.openSession();

        Student student1 = new Student("Sancho", 22);
        Student student2 = new Student("Vasok1", 18);

        session.beginTransaction();
        session.persist(student1);
        session.persist(student2);
        session.getTransaction().commit();

        session.close();

        session = sessionFactory.openSession();
        student1 = session.merge(student1);
        session.beginTransaction();
        student1.setName("DIMA");

        session.detach(student1);
        student1.setAge(33);
        session.getTransaction().commit();

        session.close();

//        Student studentById1 = session.get(Student.class, 1L);
//        System.out.println("student1: " + studentById1.toString());
//
//        Student studentById2 = session.createQuery(
//                "SELECT s from Student s where s.id = :id", Student.class)
//                .setParameter("id", 2)
//                .getSingleResult();
//        System.out.println("student2: " + studentById2.toString());
//
//        session.beginTransaction();
//        Student studentForUpdate = session.get(Student.class, 1L);
//        studentForUpdate.setAge(30);
//        studentForUpdate.setName("Dima");
//        session.getTransaction().commit();
//
//        session.beginTransaction();
//        Student studentForDelete = session.get(Student.class, 2L);
//        session.remove(studentForDelete);

//        session.createQuery("DELETE FROM Student s where s.id = 2").executeUpdate();
//        session.createNativeQuery("DELETE FROM students s WHERE s.id = 2").executeUpdate();
//        session.getTransaction().commit();
//
//        List<Student> allStudent = session.createQuery("SELECT s FROM Student s", Student.class).list();
//
//        Student studentByName = session.createQuery(
//                "SELECT s from Student s where s.name = :name", Student.class)
//                .setParameter("name", "Vasok1")
//                .getSingleResult();
//        System.out.println("student by name: " + studentByName.toString());
//
//        session.beginTransaction();
//        Student student3 = new Student("Salokhiddin", 23);
//        session.persist(student3);
//        session.getTransaction().commit();
//
//        session.close();
    }
}
