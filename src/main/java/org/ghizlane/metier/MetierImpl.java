package org.ghizlane.metier;

import org.ghizlane.entities.Compte;
import org.springframework.stereotype.Service;

@Service
public class MetierImpl implements IMetier {

    private Compte compte = new Compte(1L, 10000);

    @Override
    public void verser(double montant) {
        compte.setSolde(compte.getSolde() + montant);
        System.out.println("Versement effectué : " + montant);
    }

    @Override
    public void retirer(double montant) {
        compte.setSolde(compte.getSolde() - montant);
        System.out.println("Retrait effectué : " + montant);
    }

    @Override
    public double consulterSolde() {
        System.out.println("Consultation du solde...");
        return compte.getSolde();
    }
}