package salokh.dev;

import org.springframework.context.ApplicationContext;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    static void main() {
        ApplicationContext context = new AnnotationConfigApplicationContext("salokh.dev");

        Task task = context.getBean(Task.class);
        Task task2 = (Task) context.getBean("main-task");
        TaskManager taskManager = (TaskManager) context.getBean("taskManager");

        System.out.println(task);
        System.out.println(task2);
        System.out.println(task == task2);

        taskManager.print(task);

    }
}
