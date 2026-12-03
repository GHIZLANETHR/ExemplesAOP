package org.ghizlane.metier;

import org.ghizlane.entities.Compte;

public interface IMetier {

    void ajouterCompte(Compte compte);

    void verser(Long code, double montant);

    void retirer(Long code, double montant);

    Compte consulter(Long code);
}