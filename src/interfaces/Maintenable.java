package interfaces;


/**
 * Véhicule nécessitant un entretien régulier.
 */
public interface Maintenable {
    /**
     * Nombre de kilomètres entre deux entretiens.
     */
    int KM_ENTRE_ENTRETIENS = 10000;
    /**
     * Planifie le prochain entretien.
     *
     * @param kmProchainEntretien kilométrage du prochain entretien
     */
    void planifierEntretien(int kmProchainEntretien);
    /**
     * @return vrai si un entretien est nécessaire
     */
    boolean necessiteEntretien();
    /**
     * Effectue l'entretien du véhicule.
     */
    void effectuerEntretien();
}