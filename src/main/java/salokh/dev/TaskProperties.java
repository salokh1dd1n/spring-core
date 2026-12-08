package salokh.dev;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.Map;
import java.util.Set;

@Component
public class TaskProperties {

    @Value("${task.name}")
    private String taskName;

    @Value("${task.duration}")
    private Integer duration;

    @Value("#{'${listValues}'.split(',')}")
    private List<String> listValues;

    @Value("#{'${setValues}'.split(',')}")
    private Set<String> setValues;

    @Value("#{${mapValues}}")
    private Map<String, Integer> mapValues;

    @Override
    public String toString() {
        return "TaskProperties{" +
                "taskName='" + taskName + '\'' +
                ", duration=" + duration +
                ", listValues=" + listValues +
                ", setValues=" + setValues +
                ", mapValues=" + mapValues +
                '}';
    }
}
