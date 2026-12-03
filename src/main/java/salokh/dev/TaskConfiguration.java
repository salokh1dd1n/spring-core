package salokh.dev;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class TaskConfiguration {
    @Bean("main-task")
    public Task task(){
        return new Task();
    }

    @Bean("taskManager")
    public TaskManager taskManager(Task task){
        return new TaskManager(task);
    }
}
