package org.ghizlane.aspect;

import org.aspectj.lang.ProceedingJoinPoint;
import org.aspectj.lang.annotation.Around;
import org.aspectj.lang.annotation.Aspect;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Component;

@Aspect
@Component
public class LoggingAspect {

    private static final Logger logger =
            LoggerFactory.getLogger(LoggingAspect.class);

    @Around("execution(* org.ghizlane.metier..*(..))")
    public Object logMethod(ProceedingJoinPoint joinPoint) throws Throwable {

        String methodName = joinPoint.getSignature().getName();

        long start = System.currentTimeMillis();

        logger.info("Avant l'exécution de la méthode : {}", methodName);

        try {
            Object result = joinPoint.proceed();

            logger.info("Après l'exécution de la méthode : {}", methodName);

            return result;

        } catch (Throwable e) {

            logger.error("Erreur dans la méthode : {}", methodName, e);

            throw e;

        } finally {

            long end = System.currentTimeMillis();

            logger.info("Durée d'exécution de {} : {} ms",
                    methodName, (end - start));
        }
    }
}