package vehicules;

public class Voiture extends Vehicule{
    private int nombrePlaces;
    private String typeCarburant;
    private boolean boiteAutomatique;

    public Voiture() {
        this.nombrePlaces = 5;
        this.typeCarburant = "Essence";
        this.boiteAutomatique = false;
    }

    public Voiture(String immat, String marque, String modele, double tarif, int places, String carburant, boolean auto) {
        super(immat, marque, modele, tarif);
        this.nombrePlaces = Math.max(1, places);
        this.typeCarburant = (carburant != null && !carburant.isBlank()) ? carburant : "Essence";
        this.boiteAutomatique = auto;
    }

    public Voiture(Voiture v) {
        super(v);
        if (v == null) {
            this.nombrePlaces = 5;
            this.typeCarburant = "Essence";
            this.boiteAutomatique = false;
            return;
        }
        this.nombrePlaces = v.nombrePlaces;
        this.typeCarburant = v.typeCarburant;
        this.boiteAutomatique = v.boiteAutomatique;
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
