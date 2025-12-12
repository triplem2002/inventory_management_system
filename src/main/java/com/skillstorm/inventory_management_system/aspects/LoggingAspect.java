package com.skillstorm.inventory_management_system.aspects;

import org.aspectj.lang.JoinPoint;
import org.aspectj.lang.annotation.AfterReturning;
import org.aspectj.lang.annotation.Aspect;
import org.aspectj.lang.annotation.Before;
import org.aspectj.lang.annotation.Pointcut;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

@Aspect
public class LoggingAspect {

    Logger log = LoggerFactory.getLogger(LoggingAspect.class);

    @Pointcut("within(com.skillstorm.inventory_management_system.controllers.MovieController)")
    public void checkMovie() {}

    @Pointcut("execution(public * saveMovie(com.skillstorm.inventory_management_system.models.Movie))")
    public void checkCreateMovie() {}

    @Before("checkMovie()")
    public void movieRequest(JoinPoint joinPoint) {

        log.info("A request was made to {} with the argument(s) [{}]", 
        joinPoint.getSignature(), 
        joinPoint.getArgs());

    }

    @AfterReturning(value = "checkCreateMovie()", returning = "returnedData")
    public void movieCreation(JoinPoint joinPoint, Object returnedData) {
        // log.info("{} returned with ", returnedData)
    }

}

