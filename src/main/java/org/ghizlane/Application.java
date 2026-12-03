
package org.ghizlane;

import org.ghizlane.metier.IMetier;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class Application implements CommandLineRunner {

    private final IMetier metier;

    public Application(IMetier metier) {
        this.metier = metier;
    }

    public static void main(String[] args) {
        SpringApplication.run(Application.class, args);
    }

    @Override
    public void run(String... args) {

        System.out.println("\n===== VERSEMENT =====");
        metier.verser(2000);

        System.out.println("\n===== RETRAIT =====");
        metier.retirer(1000);

        System.out.println("\n===== CONSULTATION =====");
        System.out.println("Solde final : " + metier.consulterSolde());
    }
}
