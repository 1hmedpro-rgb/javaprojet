package test;

import clients.Client;

public class TestClient {
    public static void main(String[] args) {
        // 1. Création de deux clients avec le même numéro de permis
        Client c1 = new Client("Dupont", "Jean", "123456789", "0612345678", 1995);
        Client c2 = new Client("Martin", "Luc", "123456789", "0698765432", 1990);
        Client c3 = new Client("Durand", "Sophie", "987654321", "0611223344", 1998);

        // 2. Test == vs equals() et hashCode()
        System.out.println("\n--- Test égalité ---");
        System.out.println("c1 == c2 : " + (c1 == c2));                 // false
        System.out.println("c1.equals(c2) : " + c1.equals(c2));         // true
        System.out.println("c1.equals(c3) : " + c1.equals(c3));         // false
        System.out.println("hashCode c1 == hashCode c2 : " + (c1.hashCode() == c2.hashCode()));

        // 3. Affichage du compteur statique
        System.out.println("\n--- Compteur ---");
        System.out.println("Nombre total de clients créés : " + Client.getCompteurClients());

        // 4. Tableau de 3 clients et affichage avec for-each (toString())
        System.out.println("\n--- Liste des clients (for-each) ---");
        Client[] clients = { c1, c2, c3 };
        for (Client c : clients) {
            System.out.println(c);
        }
    }
}