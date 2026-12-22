
package com.example.taskmanager.aspect;

import org.aspectj.lang.annotation.Aspect;
import org.aspectj.lang.annotation.Pointcut;

// Central location for reusable AOP pointcuts.
@Aspect
public class AopPointcuts {

    // Matches method executions in the service layer.
    @Pointcut("execution(* com.example.taskmanager.service..*.*(..))")
    public void serviceMethods() {
    }

    // Matches public methods on our TaskRepository bean,
    // including inherited methods such as save() and findById().
    @Pointcut("bean(taskRepository) && execution(public * *(..))")
    public void repositoryMethods() {
    }

    // Matches service methods whose first declared
    // parameter is a Long, representing an ID.
    // Reuses our existing serviceMethods pointcut.
    @Pointcut("serviceMethods() && execution(* *(java.lang.Long,..))")
    public void serviceMethodsWithId() {
    }
}
