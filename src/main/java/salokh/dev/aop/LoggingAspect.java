package salokh.dev.aop;

import org.aspectj.lang.JoinPoint;
import org.aspectj.lang.annotation.*;
import org.springframework.stereotype.Component;

@Component
@Aspect
public class LoggingAspect {

    @Before("execution(* salokh.dev.TaskManager.*(..))")
    public void logBefore(JoinPoint joinPoint) {
        System.out.println("Before calling a method " +
                joinPoint.getSignature().getName());
    }

    @AfterReturning(
            value = "execution(* salokh.dev.TaskManager.*(..))",
            returning = "result")
    public void logAfterReturning(
            JoinPoint joinPoint,
            Object result
    ) {
        System.out.println("After returning result " +
                joinPoint.getSignature().getName() + " result=" + result);
    }

    @AfterThrowing(
            value = "execution(* salokh.dev.TaskManager.*(..))",
            throwing = "exc")
    public void AfterThrowing(
            JoinPoint joinPoint,
            Exception exc
    ){
        System.out.println("After throwing: " + exc.getMessage());
    }

    @After("execution(* salokh.dev.TaskManager.*(..))")
    public void after(JoinPoint joinPoint){
        System.out.println("After calling a method " + joinPoint.getSignature().getName());
    }
}
