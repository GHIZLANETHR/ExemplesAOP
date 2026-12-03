package org.ghizlane;

import org.ghizlane.entities.Compte;
import org.ghizlane.metier.IMetier;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

import java.util.Scanner;

@SpringBootApplication
public class Application implements CommandLineRunner {

    @Autowired
    private IMetier metier;

    public static void main(String[] args) {
        SpringApplication.run(Application.class, args);
    }

    @Override
    public void run(String... args) {

        Scanner scanner = new Scanner(System.in);

        try {
            System.out.println("\n===== APPLICATION BANCAIRE =====");

            // Création du compte
            System.out.print("Code du compte : ");
            Long code = Long.parseLong(scanner.nextLine());

            System.out.print("Solde initial : ");
            double solde = Double.parseDouble(scanner.nextLine());

            Compte compte = new Compte(code, solde);

            metier.ajouterCompte(compte);

            System.out.println("Compte créé avec succès !");

            boolean continuer = true;

            while (continuer) {

                System.out.println("\n===== MENU =====");
                System.out.println("V : Verser");
                System.out.println("R : Retirer");
                System.out.println("C : Consulter");
                System.out.println("Q : Quitter");

                System.out.print("Votre choix : ");

                String choix = scanner.nextLine().trim().toUpperCase();

                try {

                    switch (choix) {

                        case "V":
                            System.out.print("Montant à verser : ");
                            double montantVersement =
                                    Double.parseDouble(scanner.nextLine());

                            metier.verser(code, montantVersement);

                            System.out.println("Versement effectué !");
                            break;

                        case "R":
                            System.out.print("Montant à retirer : ");
                            double montantRetrait =
                                    Double.parseDouble(scanner.nextLine());

                            metier.retirer(code, montantRetrait);

                            System.out.println("Retrait effectué !");
                            break;

                        case "C":
                            System.out.println(metier.consulter(code));
                            break;

                        case "Q":
                            continuer = false;
                            System.out.println("Fermeture de l'application...");
                            break;

                        default:
                            System.out.println("Choix invalide !");
                    }

                    if (continuer) {
                        System.out.println("État actuel du compte : "
                                + metier.consulter(code));
                    }

                } catch (Exception e) {
                    System.out.println("Erreur : " + e.getMessage());
                }
            }

        } catch (Exception e) {
            System.out.println("Erreur application : " + e.getMessage());
        }

        System.out.println("Fin de l'application.");
    }
}