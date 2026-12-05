package test;

import clients.Client;
import clients.Entreprise;
import clients.Particulier;
import location.AgenceLocation;
import location.ContratLocation;
import vehicules.Moto;
import vehicules.Utilitaire;
import vehicules.Vehicule;
import vehicules.Voiture;

/**
 * Scénario complet de l'agence : ajout, location, statistiques et clôture.
 */
public class TestAgence {

    public static void main(String[] args) {
        AgenceLocation agence = new AgenceLocation(10, 10, 10);

        // 1. Ajout des véhicules
        System.out.println("--- Ajout des véhicules ---");
        Vehicule voiture = new Voiture("DD-444-DD", "Peugeot", "308", 50.0, 5, "Diesel", true);
        Vehicule moto = new Moto("AA-111-AA", "Yamaha", "MT-07", 45.0, 700);
        Vehicule utilitaire = new Utilitaire("BB-222-BB", "Renault", "Master", 80.0, 12.0, 1200.0);
        Vehicule moto2 = new Moto("CC-333-CC", "Honda", "CB500", 40.0, 500);
        System.out.println(agence.ajouterVehicule(voiture));
        System.out.println(agence.ajouterVehicule(moto));
        System.out.println(agence.ajouterVehicule(utilitaire));
        System.out.println(agence.ajouterVehicule(moto2));
        System.out.println("Doublon refusé : "
                + !agence.ajouterVehicule(new Voiture("DD-444-DD", "Peugeot", "308", 50.0, 5, "Diesel", true)));

        // 2. Ajout des clients
        System.out.println("\n--- Ajout des clients ---");
        Client particulier = new Particulier("Dupont", "Bimen", "123", "0600000001", 2008, true);
        Client entreprise = new Entreprise("Martin", "Raphael", "456", "0600000002", 2007,
                "AutoPro SARL", "12345678900011");
        System.out.println(agence.ajouterClient(particulier));
        System.out.println(agence.ajouterClient(entreprise));
        System.out.println(agence);

        // 3. Recherches
        System.out.println("\n--- Recherches ---");
        System.out.println(agence.rechercherParImmatriculation("dd-444-dd"));
        System.out.println(agence.rechercherParImmatriculation("ZZ-999-ZZ"));
        System.out.println(agence.rechercherClientParPermis("123"));

        // 4. Véhicules disponibles (polymorphisme)
        System.out.println();
        agence.afficherVehiculesDisponibles();

        // 5. Locations
        System.out.println("\n--- Locations ---");
        ContratLocation c1 = agence.louerVehicule(particulier, voiture, 10, 7);
        ContratLocation c2 = agence.louerVehicule(entreprise, utilitaire, 20, 8);
        ContratLocation c3 = agence.louerVehicule(particulier, moto, 15, 5);
        System.out.println(c1);
        System.out.println(c2);
        System.out.println(c3);

        // Location refusée : véhicule déjà loué
        System.out.println("\n--- Location refusée (déjà loué) ---");
        ContratLocation refuse = agence.louerVehicule(entreprise, voiture, 12, 2);
        System.out.println("Contrat : " + refuse);

        System.out.println();
        agence.afficherVehiculesDisponibles();

        // 6. Statistiques avant clôture
        System.out.println();
        agence.afficherStatistiques();
        agence.compterVehiculesParCategorie();

        // 7. Clôture
        System.out.println("\n--- Clôture ---");
        c1.cloturerContrat();
        c1.cloturerContrat(); // déjà clôturé : erreur attendue
        c2.cloturerContrat();

        // 8. Statistiques après clôture
        System.out.println();
        agence.afficherStatistiques();
        agence.afficherVehiculesDisponibles();

        // 9. Historique, entretien, catalogue
        System.out.println("\n--- Historique du client 123 ---");
        agence.afficherHistoriqueClient("123");
        System.out.println();
        agence.afficherVehiculesAEntretenir();
        System.out.println();
        agence.afficherCatalogueParCategorie();
        System.out.println();
        agence.afficherFlotte();
    }
}