package vehicules;

/**
 * Voiture de luxe avec option chauffeur et assurance supplémentaire.
 */
public class VehiculeLuxe extends Voiture {
    /**
     * Vrai si un chauffeur est inclus.
     */
    private boolean chauffeurInclus;
    /**
     * Montant journalier de l'assurance supplémentaire (positif ou nul).
     */
    private double assuranceSupplementaire;

    /**
     * Constructeur par défaut : sans chauffeur ni assurance supplémentaire.
     */
    public VehiculeLuxe() {
        super();
        this.chauffeurInclus = false;
        this.assuranceSupplementaire = 0.0;
    }

    /**
     * Constructeur d'initialisation.
     *
     * @param immat immatriculation
     * @param marque marque
     * @param modele modèle
     * @param tarif tarif journalier
     * @param places nombre de places
     * @param carburant type de carburant
     * @param auto vrai si boîte automatique
     * @param chauffeurInclus vrai si chauffeur inclus
     * @param assuranceSupplementaire assurance journalière supplémentaire
     */
    public VehiculeLuxe(String immat, String marque, String modele, double tarif,
                        int places, String carburant, boolean auto,
                        boolean chauffeurInclus, double assuranceSupplementaire) {
        super(immat, marque, modele, tarif, places, carburant, auto);
        this.chauffeurInclus = chauffeurInclus;
        this.assuranceSupplementaire = Math.max(0.0, assuranceSupplementaire);
    }

    /**
     * Constructeur de copie.
     *
     * @param v véhicule de luxe à copier (valeurs par défaut si null)
     */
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

    /**
     * @return vrai si un chauffeur est inclus
     */
    public boolean isChauffeurInclus() {
        return this.chauffeurInclus;
    }

    /**
     * Modifie l'option chauffeur.
     *
     * @param chauffeurInclus vrai si chauffeur inclus
     */
    public void setChauffeurInclus(boolean chauffeurInclus) {
        this.chauffeurInclus = chauffeurInclus;
    }

    /**
     * @return l'assurance supplémentaire journalière
     */
    public double getAssuranceSupplementaire() {
        return this.assuranceSupplementaire;
    }

    /**
     * Modifie l'assurance supplémentaire (refusée si négative).
     *
     * @param assuranceSupplementaire nouveau montant
     */
    public void setAssuranceSupplementaire(double assuranceSupplementaire) {
        if (assuranceSupplementaire < 0) {
            System.err.println("Erreur : l'assurance supplémentaire ne peut pas être négative");
            return;
        }
        this.assuranceSupplementaire = assuranceSupplementaire;
    }

    /**
     * @return le tarif journalier plus l'assurance supplémentaire
     */
    public double getTarifTotalJournalier() {
        return this.getTarifJournalier() + this.assuranceSupplementaire;
    }

    /**
     * @return une description textuelle du véhicule de luxe
     */
    @Override
    public String toString() {
        return "VehiculeLuxe{" +
                super.toString() +
                ", chauffeurInclus=" + this.chauffeurInclus +
                ", assuranceSupplementaire=" + this.assuranceSupplementaire +
                '}';
    }
}

