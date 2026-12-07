package interfaces;

import clients.Client;


/**
 * Élément pouvant être réservé par un client.
 */
public interface Reservable {
    /**
     * @return vrai si l'élément peut être réservé
     */
    boolean estDisponiblePourReservation();
    /**
     * Réserve l'élément pour un client.
     *
     * @param client client qui réserve
     * @param dureeJours durée de la réservation en jours
     */
    void reserver(Client client, int dureeJours);
    /**
     * Libère la réservation en cours.
     */
    void libererReservation();
}