package khliebnikov.dev;

import org.springframework.context.annotation.AnnotationConfigApplicationContext;

public class Main {
    public static void main(String[] args) {
        AnnotationConfigApplicationContext context =
                new AnnotationConfigApplicationContext("khliebnikov.dev");

//        TaskManager taskManager = context.getBean(TaskManager.class);
//        taskManager.printTask();
//
//        TaskExecutor taskExecutor = context.getBean(TaskExecutor.class);
//        taskExecutor.executeTask();

        TaskProperties properties = context.getBean(TaskProperties.class);
        System.out.println(properties);

        context.close();
    }
}