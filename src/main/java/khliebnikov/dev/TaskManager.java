package khliebnikov.dev;

import jakarta.annotation.PostConstruct;
import jakarta.annotation.PreDestroy;
import khliebnikov.dev.aop.Loggable;
import org.springframework.stereotype.Component;

@Component
public class TaskManager {
    private final Task task;

    public TaskManager(Task task) {
        this.task = task;
    }

    @Loggable
    public Integer printTask() {
        if (task == null) {
            System.out.println("No current task");
        } else {
            System.out.println("Current task: " + task.toString());
        }

//        throw new RuntimeException("Exception in TaskManager");
        assert task != null;
        return Math.toIntExact(task.getDuration());
    }

    @PostConstruct
    public void postConstruct() {
//        System.out.println("task manager post construct");
    }

    @PreDestroy
    public void preDestroy() {
//        System.out.println("task manager pre destroy");
    }
}