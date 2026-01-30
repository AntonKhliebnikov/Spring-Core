package khliebnikov.dev;

import jakarta.annotation.PostConstruct;
import jakarta.annotation.PreDestroy;
import org.springframework.context.annotation.Scope;
import org.springframework.stereotype.Component;

@Component
//@Scope("prototype")
public class TaskManager {
    private final Task task;

    public TaskManager(Task task) {
        this.task = task;
    }

    public void printTask() {
        if (task == null) {
            System.out.println("No current task");
        } else {
            System.out.println("Current task: " + task.toString());
        }
    }

    @PostConstruct
    public void postConstruct() {
        System.out.println("task manager post construct");
    }

    @PreDestroy
    public void preDestroy() {
        System.out.println("task manager pre destroy");
    }
}