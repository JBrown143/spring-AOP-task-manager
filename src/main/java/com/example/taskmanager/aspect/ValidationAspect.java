
package com.example.taskmanager.aspect;

import org.aspectj.lang.JoinPoint;
import org.aspectj.lang.annotation.Aspect;
import org.aspectj.lang.annotation.Before;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.core.annotation.Order;
import org.springframework.stereotype.Component;

// Identifies this class as an AOP aspect.
@Aspect

// Registers this class as a Spring-managed bean.
@Component

// Gives validation lower precedence than LoggingAspect,
// allowing logging to record rejected method calls.
@Order(2)
public class ValidationAspect {

    // Creates an SLF4J logger for this class.
    private static final Logger logger =
            LoggerFactory.getLogger(ValidationAspect.class);

    // Executes before service methods that accept an ID
    // as their first parameter.
    @Before("com.example.taskmanager.aspect.AopPointcuts.serviceMethodsWithId()")
    public void validateId(JoinPoint joinPoint) {

        // Retrieves the arguments passed into the method.
        Object[] arguments = joinPoint.getArgs();

        // Retrieves the first argument and casts it to Long.
        Long id = (Long) arguments[0];

        // Task IDs must not be null, zero or negative.
        if (id == null || id <= 0) {

            // Records the rejected argument.
            logger.warn(
                    "[VALIDATION] Invalid ID: {} | Method: {}",
                    id,
                    joinPoint.getSignature().getName()
            );

            // Prevents the original service method
            // from executing with an invalid ID.
            throw new IllegalArgumentException(
                    "Task ID must be a positive number."
            );
        }

        // Records successful validation.
        logger.info(
                "[VALIDATION] ID {} passed validation.",
                id
        );
    }
}
