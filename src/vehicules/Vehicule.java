package vehicules;


import clients.Client;
import interfaces.Assurable;
import interfaces.Reservable;

import java.util.Objects;

public abstract class Vehicule implements Assurable, Reservable{
    private static int compteurVehicules = 0;

    private String immat;
    private String marque;
    private String modele;
    private int kilometrage;
    private double tarif;
    protected EtatVehicule etat;
    private double franchise;
    private boolean assure;

    public Vehicule() {
        System.out.println("Constructeur par défaut : Création d'un véhicule");
        this.immat = "N/A";
        this.marque = "N/A";
        this.modele = "N/A";
        this.kilometrage = 0;
        this.tarif = (double)0.0F;
        this.etat = EtatVehicule.DISPONIBLE;
        this.franchise = 0.0;
        this.assure = false;
        compteurVehicules++;
    }

    public Vehicule(String immat, String marque, String modele, double tarif) {
        System.out.println("Appel du constructeur paramétré Vehicule(immat=" + immat + ", marque=" + marque + ", modele=" + modele + ", tarif=" + tarif + ")");
        this.immat = immat;
        this.marque = marque;
        this.modele = modele;
        this.tarif = Math.max(0.0, tarif); // empêche un tarif négatif
        this.kilometrage = 0;
        this.etat = EtatVehicule.DISPONIBLE;
        this.franchise = 0.0;
        this.assure = false;
        compteurVehicules++;
    }

    protected Vehicule(Vehicule v) {
        // S'il n'y a aucun véhicule à copier
        if (v == null) {
            System.out.println("Appel du constructeur par copie Vehicule(immat=null)");
            this.immat = "N/A";
            this.marque = "N/A";
            this.modele = "N/A";
            this.tarif = 0.0;
            this.kilometrage = 0;
            this.etat = EtatVehicule.DISPONIBLE;
            this.franchise = 0.0;
            this.assure = false;
            compteurVehicules++;
            return;
        }
        System.out.println("Appel du constructeur par copie Vehicule(immat=" + v.immat + ")");
        this.immat = v.immat;
        this.marque = v.marque;
        this.modele = v.modele;
        this.tarif = v.tarif;
        this.kilometrage = v.kilometrage;
        this.etat = v.etat;
        this.franchise = v.franchise;
        this.assure = v.assure;
        compteurVehicules++;
    }

    public abstract double calculerTarifLocation(int nbJours);

    public abstract String getCategorie();

    protected void journaliser(String action) {
        System.out.println("[LOG] " + getCategorie() + " " + this.immat + " : " + action);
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

    public EtatVehicule getEtat() { return this.etat; }

    public void setEtat(EtatVehicule etat) {
        if (etat == null) {
            System.out.println("Erreur : l'état ne peut pas être null");
            return;
        }
        this.etat = etat;
    }

    public boolean isDisponible () {return this.etat == EtatVehicule.DISPONIBLE;}

    public double getFranchise() { return this.franchise;}

    public void rouler(int km) {
        if (km < 0) {
            System.err.println("Erreur : Le nombre de kilomètres ne peut pas être négatif");
            return;
        }
        this.kilometrage += km;
    }

    @Override
    public double calculerPrimeAssurance() {
        return TAUX_BASE_ASSURANCE * this.tarif;
    }

    @Override
    public boolean estAssure() {
        return this.assure;
    }

    @Override
    public void souscrireAssurance(double montantFranchise) {
        if (montantFranchise < 0) {
            System.out.println("Erreur : la franchise ne peut pas être négative");
            return;
        }
        this.franchise = montantFranchise;
        this.assure = true;
    }

    @Override
    public boolean estDisponiblePourReservation() {
        return this.etat == EtatVehicule.DISPONIBLE;
    }

    @Override
    public void reserver(Client client, int dureeJours) {
        if (this.etat != EtatVehicule.DISPONIBLE) {
            System.err.println("Erreur : le véhicule " + this.immat + " ne peut pas être réservé (état actuel : " + this.etat + ")");
            return;
        }
        if (dureeJours <= 0) {
            System.err.println("Erreur : la durée de réservation doit être positive");
            return;
        }
        this.etat = EtatVehicule.LOUE;
        journaliser("réservé par " + client + " pour " + dureeJours + " jour(s)");
    }

    @Override
    public void libererReservation() {
        if (this.etat == EtatVehicule.LOUE) {
            this.etat = EtatVehicule.DISPONIBLE;
            journaliser("réservation libérée");
        }
    }

    public void afficherInfos() {
        System.out.println("Immatriculation : " + this.immat);
        System.out.println("Marque : " + this.marque);
        System.out.println("Modèle : " + this.modele);
        System.out.println("Tarif Journalier : " + this.tarif);
        System.out.println("Kilométrage : " + this.kilometrage);
        System.out.println("État : " + this.etat);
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
                ", etat =" + this.etat +
                '}';
    }
}