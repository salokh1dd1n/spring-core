package salokh.dev;

import org.springframework.context.annotation.AnnotationConfigApplicationContext;

public class Main {
    static void main() throws InterruptedException {
        AnnotationConfigApplicationContext context = new AnnotationConfigApplicationContext("salokh.dev");


         TaskManager taskManager = (TaskManager) context.getBean("taskManager");

         taskManager.printTask();

        context.close();
    }
}
