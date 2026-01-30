package khliebnikov.dev;

import jakarta.annotation.PostConstruct;
import jakarta.annotation.PreDestroy;
import org.springframework.context.annotation.Scope;
import org.springframework.stereotype.Component;

import java.util.concurrent.ThreadLocalRandom;

@Component("main-task")
@Scope("prototype")
public class Task {
    private final String name;
    private final long duration;

    public Task() {
        this.name = "task-" + ThreadLocalRandom.current().nextInt();
        this.duration = 60L;
        System.out.println("call task constructor");
    }

    @PostConstruct
    public void postConstruct() {
        System.out.println("task post construct");
    }

    @PreDestroy
    public void preDestroy() {
        System.out.println("task pre destroy");
    }

    public String getName() {
        return name;
    }

    public long getDuration() {
        return duration;
    }

    @Override
    public String toString() {
        return "Task{" +
                "name='" + name + '\'' +
                ", duration=" + duration +
                '}';
    }
}