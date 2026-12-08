package salokh.dev;

import org.springframework.context.annotation.AnnotationConfigApplicationContext;

public class Main {
    static void main() throws InterruptedException {
        AnnotationConfigApplicationContext context = new AnnotationConfigApplicationContext("salokh.dev");

        Task task1 = context.getBean(Task.class);
        Task task2 = context.getBean(Task.class);
//
        System.out.println(task1 == task2);
//
         TaskManager taskManager = (TaskManager) context.getBean("taskManager");
         taskManager.printTask();

        TaskExecuter taskExecuter = context.getBean(TaskExecuter.class);
        taskExecuter.execute();

        TaskManager taskManager2 = context.getBean(TaskManager.class);
        taskManager2.printTask();

        context.close();
    }
}
