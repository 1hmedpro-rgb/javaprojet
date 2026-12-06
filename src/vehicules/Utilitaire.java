package vehicules;

import interfaces.Maintenable;

public class Utilitaire extends Vehicule implements Maintenable {
    private double volumeChargement;
    private double capaciteCharge;
    private int kmProchainEntretien;

    public Utilitaire(String immat, String marque, String modele, double tarif, double volume, double capacite) {
        super(immat, marque, modele, tarif);
        this.volumeChargement = volume;
        this.capaciteCharge = capacite;
        this.kmProchainEntretien = KM_ENTRE_ENTRETIENS;
        System.out.println("Constructeur Utilitaire appelé");
    }

    public double getVolumeChargement() {
        return volumeChargement;
    }

    public void setVolumeChargement(double volumeChargement) {
        this.volumeChargement = volumeChargement;
    }

    public double getCapaciteCharge() {
        return capaciteCharge;
    }

    public void setCapaciteCharge(double capaciteCharge) {
        this.capaciteCharge = capaciteCharge;
    }

    public int getKmProchainEntretien() { return kmProchainEntretien; }

    public boolean peutTransporter(double poidsKg) {
        return poidsKg <= capaciteCharge;
    }

    @Override
    public String getCategorie() {
        return "Utilitaire";
    }

    @Override
    public double calculerTarifLocation(int nbJours) {
        if (nbJours <= 0) {
            return 0.0;
        }
        return getTarifJournalier() * nbJours + 20.0;
    }

    @Override
    public void planifierEntretien(int kmProchainEntretien) {
        this.kmProchainEntretien = kmProchainEntretien;
    }

    @Override
    public boolean necessiteEntretien() {
        return getKilometrage() >= this.kmProchainEntretien;
    }

    @Override
    public void effectuerEntretien() {
        setEtat(EtatVehicule.EN_MAINTENANCE);
        journaliser("entretien effectué");
        this.kmProchainEntretien = getKilometrage() + KM_ENTRE_ENTRETIENS;
        setEtat(EtatVehicule.DISPONIBLE);
    }

    @Override
    public String toString() {
        return super.toString() + " | Volume : " + volumeChargement + " m3 | Capacité : " + capaciteCharge + " kg";
    }
}
