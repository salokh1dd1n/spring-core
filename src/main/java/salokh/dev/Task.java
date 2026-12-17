package salokh.dev;

import jakarta.annotation.PostConstruct;
import jakarta.annotation.PreDestroy;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Scope;
import org.springframework.stereotype.Component;

import java.util.concurrent.ThreadLocalRandom;

@Component
public class Task {
    private final String name;
    private final Integer duration;

    public Task(
            @Value("${task.name}") String name,
            @Value("${task.duration}") Integer duration
    ) {
        this.name = name;
        this.duration = duration;
//        System.out.println("call task contructor");
    }

    @PostConstruct
    public void postConstruct(){
//        System.out.println("task post constructor");
    }

    @PreDestroy
    public void preDestroy(){
//        System.out.println("task pre destroy");
    }


    @Override
    public String toString() {
        return "Task{" +
                "name='" + name + '\'' +
                ", duration=" + duration +
                '}';
    }

    public String getName() {
        return name;
    }

    public Integer getDuration() {
        return duration;
    }
}
