package vehicules;

import interfaces.Maintenable;

public class Voiture extends Vehicule implements Maintenable {
    private int nombrePlaces;
    private String typeCarburant;
    private boolean boiteAutomatique;
    private int kmProchainEntretien;

    public Voiture() {
        this.nombrePlaces = 5;
        this.typeCarburant = "Essence";
        this.boiteAutomatique = false;
        this.kmProchainEntretien = KM_ENTRE_ENTRETIENS;
    }

    public Voiture(String immat, String marque, String modele, double tarif, int places, String carburant, boolean auto) {
        super(immat, marque, modele, tarif);
        this.nombrePlaces = Math.max(1, places);
        this.typeCarburant = (carburant != null && !carburant.isBlank()) ? carburant : "Essence";
        this.boiteAutomatique = auto;
        this.kmProchainEntretien = KM_ENTRE_ENTRETIENS;
    }

    public Voiture(Voiture v) {
        super(v);
        if (v == null) {
            this.nombrePlaces = 5;
            this.typeCarburant = "Essence";
            this.boiteAutomatique = false;
            this.kmProchainEntretien = KM_ENTRE_ENTRETIENS;
            return;
        }
        this.nombrePlaces = v.nombrePlaces;
        this.typeCarburant = v.typeCarburant;
        this.boiteAutomatique = v.boiteAutomatique;
        this.kmProchainEntretien = v.kmProchainEntretien;
    }

    public int getNombrePlaces() {
        return this.nombrePlaces;
    }

    public void setNombrePlaces(int nombrePlaces) {
        if (nombrePlaces <= 0) {
            System.err.println("Erreur : le nombre de places doit être supérieur à 0");
            return;
        }
        this.nombrePlaces = nombrePlaces;
    }

    public String getTypeCarburant() {
        return this.typeCarburant;
    }

    public void setTypeCarburant(String typeCarburant) {
        if (typeCarburant == null || typeCarburant.isBlank()) {
            System.err.println("Erreur : le type de carburant ne peut pas être vide");
            return;
        }
        this.typeCarburant = typeCarburant;
    }

    public boolean isBoiteAutomatique() {
        return this.boiteAutomatique;
    }

    public void setBoiteAutomatique(boolean boiteAutomatique) {
        this.boiteAutomatique = boiteAutomatique;
    }

    public int getKmProchainEntretien() { return this.kmProchainEntretien; }

    @Override
    public String getCategorie() {
        return "Voiture";
    }

    @Override
    public double calculerTarifLocation(int nbJours) {
        if (nbJours <= 0) {
            return 0.0;
        }
        double total = getTarifJournalier() * nbJours;
        if (nbJours >= 7) {
            total *= 0.90;
        }
        return total;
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
        return "Voiture{" +
                super.toString() +
                ", nombrePlaces=" + this.nombrePlaces +
                ", typeCarburant='" + this.typeCarburant + '\'' +
                ", boiteAutomatique=" + this.boiteAutomatique +
                '}';
    }
}
