package vehicules;

import java.util.Objects;

public class Vehicule {
    private static int compteurVehicules = 0;

    private String immat;
    private String marque;
    private String modele;
    private int kilometrage;
    private double tarif;
    private boolean disponible;

    public Vehicule() {
        System.out.println("Constructeur par défaut : Création d'un véhicule");
        this.immat = "N/A";
        this.marque = "N/A";
        this.modele = "N/A";
        this.kilometrage = 0;
        this.tarif = (double)0.0F;
        this.disponible = true;
        compteurVehicules++;
    }

    public Vehicule(String immat, String marque, String modele, double tarif) {
        System.out.println("Appel du constructeur paramétré Vehicule(immat=" + immat + ", marque=" + marque + ", modele=" + modele + ", tarif=" + tarif + ")");
        this.immat = immat;
        this.marque = marque;
        this.modele = modele;
        this.tarif = Math.max(0.0, tarif); // empêche un tarif négatif
        this.kilometrage = 0;
        this.disponible = true;
        compteurVehicules++;
    }

    public Vehicule(Vehicule v) {
        // S'il n'y a aucun véhicule à copier
        if (v == null) {
            System.out.println("Appel du constructeur par copie Vehicule(immat=null)");
            this.immat = "N/A";
            this.marque = "N/A";
            this.modele = "N/A";
            this.tarif = 0.0;
            this.kilometrage = 0;
            this.disponible = true;
            compteurVehicules++;
            return;
        }
        System.out.println("Appel du constructeur par copie Vehicule(immat=" + v.immat + ")");
        this.immat = v.immat;
        this.marque = v.marque;
        this.modele = v.modele;
        this.tarif = v.tarif;
        this.kilometrage = v.kilometrage;
        this.disponible = v.disponible;
        compteurVehicules++;
    }

    public static int getCompteurVehicules(){
        return compteurVehicules;
    }

    public String getImmat() {
        return this.immat;
    }

    public void setImmat(String immat){
        this.immat = immat;
    }

    public String getModele() {
        return this.modele;
    }

    public void setModele(String modele) {
        this.modele = modele;
    }

    public String getMarque() {
        return this.marque;
    }

    public void setMarque(String marque) {
        this.marque = marque;
    }

    public double getTarifJournalier() {
        return this.tarif;
    }

    public void setTarifJournalier(double tarif) {
        if (tarif < 0) {
            System.err.println("Erreur : le tarif journalier ne peut pas être négatif");
            return;
        }
        this.tarif = tarif;
    }

    public int getKilometrage() {
        return this.kilometrage;
    }

    public void setKilometrage(int kilometrage) {
        if (kilometrage < 0) {
            System.err.println("Erreur : le kilométrage ne peut pas être négatif");
            return;
        }
        this.kilometrage = kilometrage;
    }

    public boolean isDisponible() {
        return this.disponible;
    }

    public void setDisponible(boolean disponible) {
        this.disponible = disponible;
    }

    public void rouler(int km) {
        if (km < 0) {
            System.err.println("Erreur : Le nombre de kilomètres ne peut pas être négatif");
            return;
        }
        this.kilometrage += km;
    }

    public void afficherInfos() {
        System.out.println("Immatriculation : " + this.immat);
        System.out.println("Marque : " + this.marque);
        System.out.println("Modèle : " + this.modele);
        System.out.println("Tarif Journalier : " + this.tarif);
        System.out.println("Kilométrage : " + this.kilometrage);
        System.out.println("Disponible : " + this.disponible);
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Vehicule vehicule = (Vehicule) o;
        return Objects.equals(this.immat, vehicule.immat);
    }

    @Override
    public int hashCode() {
        return Objects.hash(this.immat);
    }

    @Override
    public String toString() {
        return "Vehicule{" +
                "immat='" + this.immat + '\'' +
                ", marque='" + this.marque + '\'' +
                ", modele='" + this.modele + '\'' +
                ", kilometrage=" + this.kilometrage +
                ", tarif=" + this.tarif +
                ", disponible=" + this.disponible +
                '}';
    }
}