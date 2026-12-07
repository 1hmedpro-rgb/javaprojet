package vehicules;

import interfaces.Maintenable;

/**
 * Moto de location, véhicule maintenable.
 */
public class Moto extends Vehicule implements Maintenable {
    /**
     * Cylindrée en cm3.
     */
    private int cylindree;
    /**
     * Kilométrage du prochain entretien.
     */
    private int kmProchainEntretien;

    /**
     * Constructeur d'initialisation.
     *
     * @param immat immatriculation
     * @param marque marque
     * @param modele modèle
     * @param tarif tarif journalier
     * @param cylindree cylindrée en cm3
     */
    public Moto(String immat, String marque, String modele, double tarif, int cylindree) {
        super(immat, marque, modele, tarif);
        this.cylindree = cylindree;
        this.kmProchainEntretien = KM_ENTRE_ENTRETIENS;
        System.out.println("--- Constructeur Moto appelé ---");
    }

    /**
     * @return la cylindrée en cm3
     */
    public int getCylindree() {
        return cylindree;
    }

    /**
     * Modifie la cylindrée.
     *
     * @param cylindree nouvelle cylindrée en cm3
     */
    public void setCylindree(int cylindree) {
        this.cylindree = cylindree;
    }

    /**
     * @return le kilométrage du prochain entretien
     */
    public int getKmProchainEntretien() { return kmProchainEntretien; }

    /**
     * @return vrai si la cylindrée dépasse 125 cm3 (permis A2 ou A requis)
     */
    public boolean necessitePermisA2ouA() { return cylindree > 125; }

    /**
     * @return la catégorie "Moto"
     */
    @Override
    public String getCategorie() {
        return "Moto";
    }

    /**
     * Calcule le tarif de location (tarif journalier × jours).
     *
     * @param nbJours durée en jours
     * @return le tarif total (0 si durée invalide)
     */
    @Override
    public double calculerTarifLocation(int nbJours) {
        if (nbJours <= 0) {
            return 0.0;
        }
        return getTarifJournalier() * nbJours;
    }

    /**
     * Planifie le prochain entretien.
     *
     * @param kmProchainEntretien kilométrage cible
     */
    @Override
    public void planifierEntretien(int kmProchainEntretien) {
        this.kmProchainEntretien = kmProchainEntretien;
    }

    /**
     * @return vrai si le kilométrage a atteint le seuil d'entretien
     */
    @Override
    public boolean necessiteEntretien() {
        return getKilometrage() >= this.kmProchainEntretien;
    }

    /**
     * Effectue l'entretien et planifie le suivant.
     */
    @Override
    public void effectuerEntretien() {
        setEtat(EtatVehicule.EN_MAINTENANCE);
        journaliser("entretien effectué");
        this.kmProchainEntretien = getKilometrage() + KM_ENTRE_ENTRETIENS;
        setEtat(EtatVehicule.DISPONIBLE);
    }

    /**
     * @return une description textuelle de la moto
     */
    @Override
    public String toString() {
        return super.toString() + " | Cylindrée : " + cylindree + " cm3";
    }
}
