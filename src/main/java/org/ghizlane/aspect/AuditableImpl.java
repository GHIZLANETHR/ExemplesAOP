package org.ghizlane.aspect;

import org.aspectj.lang.ProceedingJoinPoint;
import org.aspectj.lang.annotation.Around;
import org.aspectj.lang.annotation.Aspect;
import org.springframework.stereotype.Component;

@Aspect
@Component
public class AuditableImpl {

    @Around("@annotation(auditable)")
    public Object audit(
            ProceedingJoinPoint joinPoint,
            Auditable auditable) throws Throwable {

        System.out.println("=== AUDIT ===");

        System.out.println("Méthode : "
                + joinPoint.getSignature().getName());

        System.out.println("Rôle requis : " + auditable.value());

        Object result = joinPoint.proceed();

        System.out.println("Fin de l'audit.");

        return result;
    }
}