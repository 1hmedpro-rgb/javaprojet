package vehicules;

import interfaces.Maintenable;

public class Moto extends Vehicule implements Maintenable {
    private int cylindree;
    private int kmProchainEntretien;

    public Moto(String immat, String marque, String modele, double tarif, int cylindree) {
        super(immat, marque, modele, tarif);
        this.cylindree = cylindree;
        this.kmProchainEntretien = KM_ENTRE_ENTRETIENS;
        System.out.println("--- Constructeur Moto appelé ---");
    }

    public int getCylindree() {
        return cylindree;
    }

    public void setCylindree(int cylindree) {
        this.cylindree = cylindree;
    }

    public int getKmProchainEntretien() { return kmProchainEntretien; }

    public boolean necessitePermisA2ouA() { return cylindree > 125; }

    @Override
    public String getCategorie() {
        return "Moto";
    }

    @Override
    public double calculerTarifLocation(int nbJours) {
        if (nbJours <= 0) {
            return 0.0;
        }
        return getTarifJournalier() * nbJours;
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
        return super.toString() + " | Cylindrée : " + cylindree + " cm3";
    }
}
