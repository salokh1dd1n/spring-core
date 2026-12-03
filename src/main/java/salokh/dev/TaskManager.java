package salokh.dev;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

public class TaskManager {
    private final Task task;

    @Autowired
    public TaskManager(Task task) {
        this.task = task;
    }

    public void print(Task task){
        System.out.println("Current task " + task.toString());
    }
}
