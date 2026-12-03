
package org.ghizlane.aspect;

import org.aspectj.lang.ProceedingJoinPoint;
import org.aspectj.lang.annotation.*;

@Aspect
public class AnnotationAspect {

    @Pointcut(
            "execution(* org.ghizlane.metier..*(..))"
    )
    public void metierMethods() {
    }

    @Before("metierMethods()")
    public void beforeMethod() {
        System.out.println(
                "[ANNOTATION ASPECT] Avant la méthode"
        );
    }

    @After("metierMethods()")
    public void afterMethod() {
        System.out.println(
                "[ANNOTATION ASPECT] Après la méthode"
        );
    }

    @Around(
            "execution(double org.ghizlane.metier.IMetier.consulterSolde())"
    )
    public Object aroundMethod(
            ProceedingJoinPoint joinPoint) throws Throwable {

        System.out.println(
                "[ANNOTATION ASPECT] Avant Around"
        );

        Object resultat = joinPoint.proceed();

        System.out.println(
                "[ANNOTATION ASPECT] Après Around"
        );

        return resultat;
    }
}
