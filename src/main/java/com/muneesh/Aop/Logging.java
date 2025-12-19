package com.muneesh.Aop;

import lombok.extern.slf4j.Slf4j;
import org.aspectj.lang.annotation.After;
import org.aspectj.lang.annotation.Aspect;
import org.aspectj.lang.annotation.Before;
import org.springframework.stereotype.Component;

@Component
@Slf4j
@Aspect
public class Logging {
    @After("execution(* com.muneesh.service.*.*(..))")
    public void log(){
        log.info("Method Started");
    }


}
