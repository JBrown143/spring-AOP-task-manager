
package com.example.taskmanager.aspect;

import org.aspectj.lang.JoinPoint;
import org.aspectj.lang.annotation.After;
import org.aspectj.lang.annotation.AfterReturning;
import org.aspectj.lang.annotation.AfterThrowing;
import org.aspectj.lang.annotation.Aspect;
import org.aspectj.lang.annotation.Before;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.core.annotation.Order;
import org.springframework.stereotype.Component;

import java.util.Arrays;

// Identifies this class as an AOP aspect.
@Aspect

// Registers the aspect as a Spring-managed bean.
@Component

// Gives logging higher precedence than our future
// ValidationAspect so validation exceptions can be logged.
@Order(1)
public class LoggingAspect {

    // Creates an SLF4J logger for this class.
    private static final Logger logger =
            LoggerFactory.getLogger(LoggingAspect.class);

    // BEFORE ADVICE
    // Executes before a matched service method runs.
    // Reuses the pointcut defined in AopPointcuts.java.
    @Before("com.example.taskmanager.aspect.AopPointcuts.serviceMethods()")
    public void logBefore(JoinPoint joinPoint) {

        // Retrieves the name of the intercepted method.
        String methodName = joinPoint.getSignature().getName();

        // Retrieves the arguments passed into the method.
        String arguments = Arrays.deepToString(joinPoint.getArgs());

        // Logs the method name and its arguments.
        logger.info("[BEFORE] Method: {} | Arguments: {}",
                methodName, arguments);
    }

    // AFTER RETURNING ADVICE
    // Executes only when a matched method returns successfully.
    @AfterReturning(
            pointcut = "com.example.taskmanager.aspect.AopPointcuts.serviceMethods()",
            returning = "result"
    )
    public void logAfterReturning(JoinPoint joinPoint, Object result) {

        // Logs the method name and its returned result.
        logger.info("[SUCCESS] Method: {} | Return value: {}",
                joinPoint.getSignature().getName(), result);
    }

    // AFTER THROWING ADVICE
    // Executes when an exception escapes a matched method call.
    @AfterThrowing(
            pointcut = "com.example.taskmanager.aspect.AopPointcuts.serviceMethods()",
            throwing = "exception"
    )
    public void logAfterThrowing(
            JoinPoint joinPoint, Throwable exception) {

        // Logs the method name, exception type and message.
        logger.error("[ERROR] Method: {} | Exception: {} | Message: {}",
                joinPoint.getSignature().getName(),
                exception.getClass().getSimpleName(),
                exception.getMessage());
    }

    // AFTER ADVICE
    // Executes whether the method succeeds or throws an exception.
    @After("com.example.taskmanager.aspect.AopPointcuts.serviceMethods()")
    public void logAfter(JoinPoint joinPoint) {

        logger.info("[AFTER] Method execution finished: {}",
                joinPoint.getSignature().getName());
    }
}
