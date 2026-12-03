package org.ghizlane.metier;

import org.ghizlane.entities.Compte;
import org.springframework.stereotype.Service;

import java.util.HashMap;
import java.util.Map;

@Service
public class MetierImpl implements IMetier {

    private final Map<Long, Compte> comptes = new HashMap<>();

    @Override
    public void ajouterCompte(Compte compte) {
        comptes.put(compte.getCode(), compte);
    }

    @Override
    public void verser(Long code, double montant) {
        Compte compte = consulter(code);
        compte.setSolde(compte.getSolde() + montant);
    }

    @Override
    public void retirer(Long code, double montant) {
        Compte compte = consulter(code);
        compte.setSolde(compte.getSolde() - montant);
    }

    @Override
    public Compte consulter(Long code) {
        Compte compte = comptes.get(code);

        if (compte == null) {
            throw new RuntimeException("Compte introuvable !");
        }

        return compte;
    }
}