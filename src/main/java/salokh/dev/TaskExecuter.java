package salokh.dev;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

@Component
public class TaskExecuter {
    private final Task task;

    @Autowired
    public TaskExecuter(Task task) {
        this.task = task;
    }

    public void execute() {
        System.out.printf(
                "Executing task '%s' (duration: %d seconds)%n",
                task.getName(),
                task.getDuration()
        );
    }
}
