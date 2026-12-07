package vehicules;

import interfaces.Maintenable;

/**
 * Véhicule utilitaire de location, véhicule maintenable.
 */
public class Utilitaire extends Vehicule implements Maintenable {
    /**
     * Volume de chargement en m3.
     */
    private double volumeChargement;
    /**
     * Capacité de charge en kg.
     */
    private double capaciteCharge;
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
     * @param volume volume de chargement en m3
     * @param capacite capacité de charge en kg
     */
    public Utilitaire(String immat, String marque, String modele, double tarif, double volume, double capacite) {
        super(immat, marque, modele, tarif);
        this.volumeChargement = volume;
        this.capaciteCharge = capacite;
        this.kmProchainEntretien = KM_ENTRE_ENTRETIENS;
        System.out.println("Constructeur Utilitaire appelé");
    }

    /**
     * @return le volume de chargement en m3
     */
    public double getVolumeChargement() {
        return volumeChargement;
    }

    /**
     * Modifie le volume de chargement.
     *
     * @param volumeChargement nouveau volume en m3
     */
    public void setVolumeChargement(double volumeChargement) {
        this.volumeChargement = volumeChargement;
    }

    /**
     * @return la capacité de charge en kg
     */
    public double getCapaciteCharge() {
        return capaciteCharge;
    }

    /**
     * Modifie la capacité de charge.
     *
     * @param capaciteCharge nouvelle capacité en kg
     */
    public void setCapaciteCharge(double capaciteCharge) {
        this.capaciteCharge = capaciteCharge;
    }

    /**
     * @return le kilométrage du prochain entretien
     */
    public int getKmProchainEntretien() { return kmProchainEntretien; }

    /**
     * Indique si le véhicule peut transporter une charge.
     *
     * @param poidsKg poids de la charge en kg
     * @return vrai si le poids ne dépasse pas la capacité
     */
    public boolean peutTransporter(double poidsKg) {
        return poidsKg <= capaciteCharge;
    }

    /**
     * @return la catégorie "Utilitaire"
     */
    @Override
    public String getCategorie() {
        return "Utilitaire";
    }

    /**
     * Calcule le tarif de location (tarif × jours + 20 de forfait).
     *
     * @param nbJours durée en jours
     * @return le tarif total (0 si durée invalide)
     */
    @Override
    public double calculerTarifLocation(int nbJours) {
        if (nbJours <= 0) {
            return 0.0;
        }
        return getTarifJournalier() * nbJours + 20.0;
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
     * @return une description textuelle de l'utilitaire
     */
    @Override
    public String toString() {
        return super.toString() + " | Volume : " + volumeChargement + " m3 | Capacité : " + capaciteCharge + " kg";
    }
}
