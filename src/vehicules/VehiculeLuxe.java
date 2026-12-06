package vehicules;

public class VehiculeLuxe extends Voiture {
    private boolean chauffeurInclus;
    private double assuranceSupplementaire;

    public VehiculeLuxe() {
        super();
        this.chauffeurInclus = false;
        this.assuranceSupplementaire = 0.0;
    }

    public VehiculeLuxe(String immat, String marque, String modele, double tarif,
                        int places, String carburant, boolean auto,
                        boolean chauffeurInclus, double assuranceSupplementaire) {
        super(immat, marque, modele, tarif, places, carburant, auto);
        this.chauffeurInclus = chauffeurInclus;
        this.assuranceSupplementaire = Math.max(0.0, assuranceSupplementaire);
    }

    public VehiculeLuxe(VehiculeLuxe v) {
        super(v);
        if (v == null) {
            this.chauffeurInclus = false;
            this.assuranceSupplementaire = 0.0;
            return;
        }
        this.chauffeurInclus = v.chauffeurInclus;
        this.assuranceSupplementaire = v.assuranceSupplementaire;
    }

    public boolean isChauffeurInclus() {
        return this.chauffeurInclus;
    }

    public void setChauffeurInclus(boolean chauffeurInclus) {
        this.chauffeurInclus = chauffeurInclus;
    }

    public double getAssuranceSupplementaire() {
        return this.assuranceSupplementaire;
    }

    public void setAssuranceSupplementaire(double assuranceSupplementaire) {
        if (assuranceSupplementaire < 0) {
            System.err.println("Erreur : l'assurance supplémentaire ne peut pas être négative");
            return;
        }
        this.assuranceSupplementaire = assuranceSupplementaire;
    }

    public double getTarifTotalJournalier() {
        return this.getTarifJournalier() + this.assuranceSupplementaire;
    }

    @Override
    public String toString() {
        return "VehiculeLuxe{" +
                super.toString() +
                ", chauffeurInclus=" + this.chauffeurInclus +
                ", assuranceSupplementaire=" + this.assuranceSupplementaire +
                '}';
    }
}

