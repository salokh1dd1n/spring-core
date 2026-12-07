package salokh.dev;

import org.springframework.context.ApplicationContext;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    static void main() {
        ApplicationContext context = new AnnotationConfigApplicationContext("salokh.dev");

        Task task1 = context.getBean(Task.class);
        Task task2 = context.getBean(Task.class);
//
        System.out.println(task1 == task2);
//
         TaskManager taskManager = (TaskManager) context.getBean("taskManager");
         taskManager.printTask();

        TaskExecuter taskExecuter = context.getBean(TaskExecuter.class);
        taskExecuter.execute();
    }
}
