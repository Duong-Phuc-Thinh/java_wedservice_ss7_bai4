package com.elearning.aspect;

import org.aspectj.lang.JoinPoint;
import org.aspectj.lang.annotation.AfterThrowing;
import org.aspectj.lang.annotation.Aspect;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Component;

@Aspect
@Component
public class ServiceExceptionAuditAspect {

    private static final Logger log = LoggerFactory.getLogger(ServiceExceptionAuditAspect.class);

    @AfterThrowing(pointcut = "execution(* com.elearning.service..*(..))", throwing = "exception")
    public void auditServiceException(JoinPoint joinPoint, Throwable exception) {
        log.error("AUDIT: Exception tai {} voi message noi bo: {}",
                joinPoint.getSignature().toShortString(),
                exception.getMessage(),
                exception);
    }
}
