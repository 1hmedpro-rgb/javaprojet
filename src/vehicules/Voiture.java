package vehicules;

import interfaces.Maintenable;

/**
 * Voiture de location, véhicule maintenable.
 * Le tarif bénéficie d'une remise de 10 % à partir de 7 jours.
 */
public class Voiture extends Vehicule implements Maintenable {
    /**
     * Nombre de places (au moins 1).
     */
    private int nombrePlaces;
    /**
     * Type de carburant.
     */
    private String typeCarburant;
    /**
     * Vrai si la boîte est automatique.
     */
    private boolean boiteAutomatique;
    /**
     * Kilométrage du prochain entretien.
     */
    private int kmProchainEntretien;

    /**
     * Constructeur par défaut : 5 places, essence, boîte manuelle.
     */
    public Voiture() {
        this.nombrePlaces = 5;
        this.typeCarburant = "Essence";
        this.boiteAutomatique = false;
        this.kmProchainEntretien = KM_ENTRE_ENTRETIENS;
    }

    /**
     * Constructeur d'initialisation.
     *
     * @param immat immatriculation
     * @param marque marque
     * @param modele modèle
     * @param tarif tarif journalier
     * @param places nombre de places (minimum 1)
     * @param carburant type de carburant ("Essence" si vide)
     * @param auto vrai si boîte automatique
     */
    public Voiture(String immat, String marque, String modele, double tarif, int places, String carburant, boolean auto) {
        super(immat, marque, modele, tarif);
        this.nombrePlaces = Math.max(1, places);
        this.typeCarburant = (carburant != null && !carburant.isBlank()) ? carburant : "Essence";
        this.boiteAutomatique = auto;
        this.kmProchainEntretien = KM_ENTRE_ENTRETIENS;
    }

    /**
     * Constructeur de copie.
     *
     * @param v voiture à copier (valeurs par défaut si null)
     */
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

    /**
     * @return le nombre de places
     */
    public int getNombrePlaces() {
        return this.nombrePlaces;
    }

    /**
     * Modifie le nombre de places (refusé si inférieur ou égal à 0).
     *
     * @param nombrePlaces nouveau nombre de places
     */
    public void setNombrePlaces(int nombrePlaces) {
        if (nombrePlaces <= 0) {
            System.err.println("Erreur : le nombre de places doit être supérieur à 0");
            return;
        }
        this.nombrePlaces = nombrePlaces;
    }

    /**
     * @return le type de carburant
     */
    public String getTypeCarburant() {
        return this.typeCarburant;
    }

    /**
     * Modifie le carburant (refusé si vide).
     *
     * @param typeCarburant nouveau type de carburant
     */
    public void setTypeCarburant(String typeCarburant) {
        if (typeCarburant == null || typeCarburant.isBlank()) {
            System.err.println("Erreur : le type de carburant ne peut pas être vide");
            return;
        }
        this.typeCarburant = typeCarburant;
    }

    /**
     * @return vrai si la boîte est automatique
     */
    public boolean isBoiteAutomatique() {
        return this.boiteAutomatique;
    }

    /**
     * Modifie le type de boîte.
     *
     * @param boiteAutomatique vrai pour une boîte automatique
     */
    public void setBoiteAutomatique(boolean boiteAutomatique) {
        this.boiteAutomatique = boiteAutomatique;
    }

    /**
     * @return le kilométrage du prochain entretien
     */
    public int getKmProchainEntretien() { return this.kmProchainEntretien; }

    /**
     * @return la catégorie "Voiture"
     */
    @Override
    public String getCategorie() {
        return "Voiture";
    }

    /**
     * Calcule le tarif avec 10 % de remise à partir de 7 jours.
     *
     * @param nbJours durée de la location en jours
     * @return le tarif total (0 si durée invalide)
     */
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
     * @return une description textuelle de la voiture
     */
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
