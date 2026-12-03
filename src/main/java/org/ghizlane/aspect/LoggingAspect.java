
package org.ghizlane.aspect;

import org.aspectj.lang.ProceedingJoinPoint;
import org.aspectj.lang.annotation.After;
import org.aspectj.lang.annotation.AfterReturning;
import org.aspectj.lang.annotation.AfterThrowing;
import org.aspectj.lang.annotation.Around;
import org.aspectj.lang.annotation.Aspect;
import org.aspectj.lang.annotation.Before;
import org.aspectj.lang.annotation.Pointcut;
import org.springframework.stereotype.Component;
import org.aspectj.lang.annotation.DeclareParents;

@Aspect
@Component
public class LoggingAspect {

    // Pointcut : cible les méthodes du package metier
    @Pointcut("execution(* org.ghizlane.metier..*(..))")
    public void metierMethods() {
    }

    // Avant l'exécution
    @Before("metierMethods()")
    public void avantExecution() {
        System.out.println(">>> Avant l'exécution de la méthode");
    }

    // Après l'exécution
    @After("metierMethods()")
    public void apresExecution() {
        System.out.println(">>> Après l'exécution de la méthode");
    }

    // Après un retour normal
    @AfterReturning(
            pointcut = "metierMethods()",
            returning = "result"
    )
    public void apresRetour(Object result) {
        System.out.println(">>> Résultat retourné : " + result);
    }

    // En cas d'exception
    @AfterThrowing(
            pointcut = "metierMethods()",
            throwing = "exception"
    )
    public void apresErreur(Exception exception) {
        System.out.println(">>> Erreur : " + exception.getMessage());
    }

    // Autour de l'exécution
    @Around("execution(* org.ghizlane.metier.IMetier.consulterSolde(..))")
    public Object autourExecution(ProceedingJoinPoint joinPoint)
            throws Throwable {

        System.out.println(">>> Début de consulterSolde()");

        Object resultat = joinPoint.proceed();

        System.out.println(">>> Fin de consulterSolde()");

        return resultat;
    }
    @DeclareParents(
            value = "org.ghizlane.metier.MetierImpl+",
            defaultImpl = AuditableImpl.class
    )
    public static Auditable auditable;
}
