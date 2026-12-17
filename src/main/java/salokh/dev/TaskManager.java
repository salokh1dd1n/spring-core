package salokh.dev;

import jakarta.annotation.PostConstruct;
import jakarta.annotation.PreDestroy;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Scope;
import org.springframework.stereotype.Component;
import salokh.dev.aop.Loggable;

@Component
public class TaskManager {

    private final Task task;

    @Autowired
    public TaskManager(Task task) {
        this.task = task;
    }

//    @PostConstruct
//    public void postConstruct(){
//        System.out.println("taskManager post construct");
//    }

//    @PreDestroy
//    public void preDestroy(){
//        System.out.println("taskManger pre destroy");
//    }


    @Loggable(times = 3)
    public Integer printTask(){
        System.out.println("Current task " + task.toString());
//        throw new RuntimeException("Exception in printTask");
        return task.getDuration();
    }
}
