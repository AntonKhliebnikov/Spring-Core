package khliebnikov.dev.aop;

import org.aspectj.lang.JoinPoint;
import org.aspectj.lang.ProceedingJoinPoint;
import org.aspectj.lang.annotation.*;
import org.springframework.stereotype.Component;

@Component
@Aspect
public class LoggingAspect {

//    @Before("execution(* khliebnikov.dev.TaskManager.*(..))")
//    public void logBefore(JoinPoint joinPoint) {
//        System.out.println("Before method call: " +
//                joinPoint.getSignature().getName());
//    }
//
//    @AfterReturning(
//            value = "execution(* khliebnikov.dev.TaskManager.*(..))",
//            returning = "result"
//    )
//    public void logAfterReturning(
//            JoinPoint joinPoint,
//            Object result
//    ) {
//        System.out.println("After the result is returned: " +
//                joinPoint.getSignature().getName() + " result = " + result);
//    }
//
//    @AfterThrowing(
//            value = "execution(* khliebnikov.dev.TaskManager.*(..))",
//            throwing = "exc"
//    )
//    public void logAfterThrowing(
//            JoinPoint joinPoint,
//            Exception exc
//    ) {
//        System.out.println("After exception: " + exc.getMessage());
//    }
//
//    @After("execution(* khliebnikov.dev.TaskManager.*(..))")
//    public void after(JoinPoint joinPoint) {
//        System.out.println("After executing the method: " +
//                joinPoint.getSignature().getName());
//    }

    //    @Around("execution(* khliebnikov.dev.TaskManager.*(..))")
//    public Object logAround(ProceedingJoinPoint proceedingJoinPoint) throws Throwable {
//        System.out.println("Before method");
//        Object result = proceedingJoinPoint.proceed();
//        System.out.println("After method");
//        return result;
//    }
    @Before("@annotation(loggable)")
    public void log(
            JoinPoint joinPoint,
            Loggable loggable
    ) {
        for (int i = 0; i < loggable.times(); i++) {
            System.out.printf("LOG %s: before method=%s\n",
                    loggable.value(),
                    joinPoint.getSignature().getName());
        }
    }
}
