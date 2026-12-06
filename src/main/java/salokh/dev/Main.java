package salokh.dev;

import org.springframework.context.ApplicationContext;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    static void main() {
        ApplicationContext context = new AnnotationConfigApplicationContext("salokh.dev");

        Task mainTask = (Task) context.getBean("main-task");
//        Task notMainTask = (Task) context.getBean("not-main-task");
//
//        System.out.println(task);
//        System.out.println(task2);
//        System.out.println(task == task2);

         TaskManager taskManager = (TaskManager) context.getBean("taskManager");
         taskManager.printTask();

    }
}
