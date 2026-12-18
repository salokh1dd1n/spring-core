package salokh.dev;

import org.hibernate.SessionFactory;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;
import salokh.dev.service.StudentService;

public class Main {
    static void main(String[] args) {
        AnnotationConfigApplicationContext context =
                new AnnotationConfigApplicationContext(HibernateConfiguration.class);

        SessionFactory sessionFactory = context.getBean(SessionFactory.class);
        StudentService studentService = context.getBean(StudentService.class);

        Student student1 = new Student("Sancho", 22);
        Student student2 = new Student("Dima", 18);

        studentService.saveStudent(student1);
        studentService.saveStudent(student2);


    }
}
