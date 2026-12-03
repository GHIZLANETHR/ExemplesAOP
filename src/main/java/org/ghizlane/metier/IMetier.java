
package org.ghizlane.metier;

public interface IMetier {

    void verser(double montant);

    void retirer(double montant);

    double consulterSolde();
}
