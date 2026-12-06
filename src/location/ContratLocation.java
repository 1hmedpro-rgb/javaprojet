package location;

import clients.Client;
import vehicules.Vehicule;

import java.util.Objects;

/**
 * Contrat de location entre un client et un véhicule.
 * Deux contrats sont égaux s'ils ont le même client, le même véhicule et la même date de début.
 */
public class ContratLocation {

    private Client client;
    private Vehicule vehicule;
    private int dateDebut;
    private int dureeJours;
    private boolean cloture;

    /**
     * Retourne le client du contrat.
     *
     * @return le client
     */
    public Client getClient() {
        return client;
    }

    /**
     * Retourne le jour de début du contrat.
     *
     * @return le numéro du jour, de 1 à 365
     */
    public int getDateDebut() {
        return dateDebut;
    }

    /**
     * Retourne la durée du contrat.
     *
     * @return la durée en jours
     */
    public int getDureeJours() {
        return dureeJours;
    }

    /**
     * Retourne le véhicule loué.
     *
     * @return le véhicule
     */
    public Vehicule getVehicule() {
        return vehicule;
    }

    /**
     * Indique si le contrat est clôturé.
     *
     * @return true si le contrat est clôturé
     */
    public boolean isCloture(){
        return cloture;
    }

    /**
     * Crée un contrat en cours et réserve le véhicule.
     * L'agence vérifie avant que le véhicule est disponible.
     *
     * @param client     le client qui loue
     * @param vehicule   le véhicule loué
     * @param dateDebut  le jour de début, de 1 à 365
     * @param dureeJours la durée en jours
     */
    public ContratLocation(Client client, Vehicule vehicule, int dateDebut, int dureeJours){
        this.client = client;
        this.vehicule = vehicule;
        this.dateDebut = dateDebut;
        this.dureeJours = dureeJours;
        this.cloture = false;
        if (vehicule != null) {
            vehicule.reserver(client, dureeJours);
        }
    }

    /**
     * Calcule le montant du contrat : le tarif du véhicule pour la durée, moins la remise du client.
     *
     * @return le montant total en euros
     */
    public double calculerMontantTotal(){
        double tarif = vehicule.calculerTarifLocation(dureeJours);
        double remise = (client != null) ? client.calculerRemise() : 0.0;
        return tarif * (1 - remise);
    }

    /**
     * Clôture le contrat et rend le véhicule disponible.
     * Ne fait rien si le contrat est déjà clôturé.
     */
    public void cloturerContrat(){
        if (cloture) {
            System.out.println("Erreur : ce contrat est déjà clôturé");
            return;
        }
        cloture = true;
        if (vehicule != null) {
            vehicule.libererReservation();
        }
    }

    /**
     * Retourne les informations du contrat sur une ligne.
     *
     * @return le client, le véhicule, les dates et l'état du contrat
     */
    @Override
    public String toString() {
        return "Client : " + client
                + " | Véhicule : " + vehicule
                + " | Jour de début : " + dateDebut
                + " | Durée : " + dureeJours + " jours"
                + " | Montant : " + String.format("%.2f", calculerMontantTotal()) + " EUR"
                + " | État : " + (cloture ? "clôturé" : "en cours");
    }

    /**
     * Compare deux contrats par leur client, leur véhicule et leur date de début.
     *
     * @param obj l'objet à comparer
     * @return true si les trois valeurs sont égales
     */
    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (obj == null || getClass() != obj.getClass()) return false;
        ContratLocation autre = (ContratLocation) obj;
        return this.client.equals(autre.client)
                && this.vehicule.equals(autre.vehicule)
                && this.dateDebut == autre.dateDebut;
    }

    /**
     * Retourne le code de hachage, calculé avec le client, le véhicule et la date de début.
     *
     * @return le code de hachage
     */
    @Override
    public int hashCode(){
        return Objects.hash(client, vehicule, dateDebut);
    }

}
