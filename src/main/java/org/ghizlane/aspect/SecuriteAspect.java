package org.ghizlane.aspect;

import org.aspectj.lang.ProceedingJoinPoint;
import org.aspectj.lang.annotation.Around;
import org.aspectj.lang.annotation.Aspect;
import org.springframework.stereotype.Component;

import java.util.Scanner;

@Aspect
@Component
public class SecuriteAspect {

    @Around("execution(* org.ghizlane.Application.run(..))")
    public Object authentification(
            ProceedingJoinPoint joinPoint) throws Throwable {

        Scanner scanner = new Scanner(System.in);

        System.out.println("===== AUTHENTIFICATION =====");

        System.out.print("Username : ");
        String username = scanner.nextLine();

        System.out.print("Password : ");
        String password = scanner.nextLine();

        if (username.equals("admin") &&
                password.equals("1234")) {

            System.out.println("Authentification réussie !");
            System.out.println("Accès autorisé.");

            return joinPoint.proceed();

        } else {

            throw new RuntimeException(
                    "Access Denied ! Identifiants incorrects."
            );
        }
    }
}