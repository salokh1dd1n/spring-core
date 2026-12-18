package salokh.dev;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;
import salokh.dev.service.GroupService;
import salokh.dev.service.ProfileService;
import salokh.dev.service.StudentService;

import java.time.LocalDateTime;
import java.util.List;

public class Main {
    static void main(String[] args) {
        AnnotationConfigApplicationContext context =
                new AnnotationConfigApplicationContext(HibernateConfiguration.class);

        SessionFactory sessionFactory = context.getBean(SessionFactory.class);

        StudentService studentService = context.getBean(StudentService.class);
        ProfileService profileService = context.getBean(ProfileService.class);
        GroupService groupService = context.getBean(GroupService.class);

        Group group1 = groupService.saveGroup("1", 2024L);
        Group group2 = groupService.saveGroup("2", 2024L);
        Group group3 = groupService.saveGroup("3", 2024L);

        Student student1 = new Student("Sancho", 22, group1);
        Student student2 = new Student("Dima", 18, group1);

        studentService.saveStudent(student1);
        studentService.saveStudent(student2);

        System.out.println("__________________");
        System.out.println();
        groupService.findAll();
//        var session = sessionFactory.openSession();
//
//        group1 = session.get(Group.class, 1L);
//        session.close();
//
//        List<Student> studentList = group1.getStudentList();
//        studentList.forEach(System.out::println);



    }
}
