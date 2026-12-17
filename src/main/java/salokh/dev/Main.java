package salokh.dev;

import org.springframework.context.annotation.AnnotationConfigApplicationContext;
import org.springframework.scheduling.config.Task;

public class Main {
    static void main() throws InterruptedException {
        AnnotationConfigApplicationContext context = new AnnotationConfigApplicationContext("salokh.dev");


        TaskManager taskManager = (TaskManager) context.getBean("taskManager");
        taskManager.printTask();

        TaskExecuter taskExecuter = context.getBean(TaskExecuter.class);
        taskExecuter.execute();

        context.close();
    }
}
