package interfaces;

import clients.Client;

// Élément pouvant être réservé par un client.

public interface Reservable {
    boolean estDisponiblePourReservation();
    void reserver(Client client, int dureeJours);
    void libererReservation();
}