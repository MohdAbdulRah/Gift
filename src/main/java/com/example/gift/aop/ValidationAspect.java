package com.example.gift.aop;

import org.aspectj.lang.ProceedingJoinPoint;
import org.aspectj.lang.annotation.Around;
import org.aspectj.lang.annotation.Aspect;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Component;

@Aspect
@Component
public class ValidationAspect {
    private static final Logger logger = LoggerFactory.getLogger(ValidationAspect.class);

    @Around("execution(* com.example.gift.controllers.JobController.getJobById(..)) && args(postId)")
    public Object validateInput(ProceedingJoinPoint jp,int postId) throws Throwable {
        if(postId < 0){
            logger.info("Recieved Negative Value");
            postId = -postId;
            logger.info("Made Positive Value ");
        }
        Object obj = jp.proceed(new Object[]{postId});

        return obj;

    }
}
