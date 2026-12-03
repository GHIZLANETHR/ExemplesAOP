package org.ghizlane.aspect;

import org.ghizlane.entities.Compte;
import org.ghizlane.metier.IMetier;
import org.aspectj.lang.ProceedingJoinPoint;
import org.aspectj.lang.annotation.Around;
import org.aspectj.lang.annotation.Aspect;
import org.aspectj.lang.annotation.Pointcut;
import org.aspectj.lang.annotation.AfterReturning;
import org.aspectj.lang.annotation.Before;
import org.aspectj.lang.annotation.AfterThrowing;
import org.springframework.stereotype.Component;

@Aspect
@Component
public class AnnotationAspect {

    @Around("execution(* org.ghizlane.metier.MetierImpl.retirer(..)) && args(code,montant)")
    public Object verifierSolde(
            ProceedingJoinPoint joinPoint,
            Long code,
            double montant) throws Throwable {

        IMetier metier = (IMetier) joinPoint.getTarget();

        Compte compte = metier.consulter(code);

        if (compte.getSolde() < montant) {

            throw new RuntimeException(
                    "Solde insuffisant ! Retrait impossible."
            );
        }

        // Si le solde est suffisant, on autorise le retrait.
        return joinPoint.proceed();
    }
}