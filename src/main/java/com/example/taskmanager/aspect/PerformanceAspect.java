
package com.example.taskmanager.aspect;

import org.aspectj.lang.ProceedingJoinPoint;
import org.aspectj.lang.annotation.Around;
import org.aspectj.lang.annotation.Aspect;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Component;

// Identifies this class as an AOP aspect.
@Aspect

// Registers this class as a Spring-managed bean.
@Component
public class PerformanceAspect {

    // Creates an SLF4J logger associated with this class.
    private static final Logger logger =
            LoggerFactory.getLogger(PerformanceAspect.class);

    // Reuses our repository pointcut to intercept
    // repository method executions.
    @Around("com.example.taskmanager.aspect.AopPointcuts.repositoryMethods()")
    public Object measureExecutionTime(
            ProceedingJoinPoint joinPoint) throws Throwable {

        // Records the starting time in nanoseconds.
        long startTime = System.nanoTime();

        try {

            // Executes the intercepted repository method
            // and returns its original result.
            return joinPoint.proceed();

        } finally {

            // Records the finishing time.
            long endTime = System.nanoTime();

            // Converts elapsed nanoseconds into milliseconds.
            double executionTime =
                    (endTime - startTime) / 1_000_000.0;

            // Logs the repository method and elapsed time.
            logger.info(
                    "[PERFORMANCE] Repository method: {} | Execution time: {} ms",
                    joinPoint.getSignature().getName(),
                    executionTime
            );
        }
    }
}
