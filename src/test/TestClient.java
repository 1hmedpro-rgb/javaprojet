package test;

import clients.Client;

public class TestClient {
    public static void main(String[] args) {
        int anneeCourante = 2026;

        // Client complet (constructeur d'initialisation)
        Client c1 = new Client("Dupont", "Bimen", "123456789", "0612345678", 1995);

        // Client copie (constructeur de copie)
        Client c2 = new Client(c1);

        System.out.println("Client 1 (complet)");
        afficherClient(c1, anneeCourante);

        System.out.println("\nClient 2 (copie)");
        afficherClient(c2, anneeCourante);
    }

    private static void afficherClient(Client c, int anneeCourante) {
        System.out.println("Nom : " + c.nom);
        System.out.println("Prénom : " + c.prenom);
        System.out.println("Numéro de permis : " + c.numeroPermis);
        System.out.println("Téléphone : " + c.telephone);
        System.out.println("Année de naissance : " + c.anneeNaissance);
        System.out.println("Âge : " + c.calculerAge(anneeCourante) + " ans");
    }
}
