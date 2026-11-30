package com.example.gift.aop;

import org.aspectj.lang.JoinPoint;
import org.aspectj.lang.annotation.After;
import org.aspectj.lang.annotation.AfterThrowing;
import org.aspectj.lang.annotation.Aspect;
import org.aspectj.lang.annotation.Before;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Component;

@Component
@Aspect
public class LoggingAspect {
    private static final Logger LOGGER = LoggerFactory.getLogger(LoggingAspect.class);

//      "execution(* *.*(..)"   //* for all and .. for all args
    @Before("execution(* com.example.gift.controllers.JobController.getAllJobs(..)) || execution(* com.example.gift.controllers.JobController.addJob(..))")   //execution(returntype class-name.method-name(args))
    public void logMethodCall(JoinPoint jp){
        LOGGER.info("Method Called "+jp.getSignature().getName());
    }
    @After("execution(* com.example.gift.controllers.JobController.getAllJobs(..)) || execution(* com.example.gift.controllers.JobController.addJob(..))")   //execution(returntype class-name.method-name(args))
    public void logMethodExecuted(JoinPoint jp){
        LOGGER.info("Method Executed "+jp.getSignature().getName());
    }
    @AfterThrowing("execution(* com.example.gift.controllers.JobController.getAllJobs(..)) || execution(* com.example.gift.controllers.JobController.addJob(..))")   //execution(returntype class-name.method-name(args))
    public void logMethodThrown(JoinPoint jp){
        LOGGER.info("Method Has Some Issues "+jp.getSignature().getName());
    }
    @After("execution(* com.example.gift.controllers.JobController.getAllJobs(..)) || execution(* com.example.gift.controllers.JobController.addJob(..))")   //execution(returntype class-name.method-name(args))
    public void logMethodReturned(JoinPoint jp){
        LOGGER.info("Method Returned "+jp.getSignature().getName());
    }
}
