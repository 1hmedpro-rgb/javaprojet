package interfaces;


/**
 * Véhicule pouvant être assuré.
 */
public interface Assurable {
    /**
     * Taux de base servant au calcul de la prime d'assurance.
     */
    double TAUX_BASE_ASSURANCE = 0.03;
    /**
     * @return le montant de la prime d'assurance
     */
    double calculerPrimeAssurance();
    /**
     * @return vrai si le véhicule est assuré
     */
    boolean estAssure();
    /**
     * Souscrit une assurance.
     *
     * @param montantFranchise montant de la franchise
     */
    void souscrireAssurance(double montantFranchise);
}