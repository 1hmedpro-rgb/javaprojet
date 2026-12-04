package test;

import vehicules.Vehicule;

public class TestVehicules {
    public static void main(String[] args) {
        // 1. Création de deux véhicules avec la même immatriculation
        Vehicule v1 = new Vehicule("AB-123-CD", "Renault", "Clio", 35.0);
        Vehicule v2 = new Vehicule("AB-123-CD", "Peugeot", "208", 40.0);
        Vehicule v3 = new Vehicule("EF-456-GH", "Toyota", "Yaris", 38.0);

        // 2. Test == vs equals() et hashCode()
        System.out.println("--- Test égalité ---");
        System.out.println("v1 == v2 : " + (v1 == v2));                 // false
        System.out.println("v1.equals(v2) : " + v1.equals(v2));         // true
        System.out.println("v1.equals(v3) : " + v1.equals(v3));         // false
        System.out.println("hashCode v1 == hashCode v2 : " + (v1.hashCode() == v2.hashCode()));

        // 3. Test des validations dans les setters
        System.out.println("\n--- Test validations setters ---");
        v1.setTarifJournalier(-10.0); // doit afficher une erreur et ignorer
        v1.setKilometrage(-50);       // doit afficher une erreur et ignorer
        System.out.println("Tarif après tentative négative : " + v1.getTarifJournalier());
        System.out.println("Kilométrage après tentative négative : " + v1.getKilometrage());

        // 4. Affichage du compteur statique
        System.out.println("\n--- Compteur ---");
        System.out.println("Nombre total de véhicules créés : " + Vehicule.getCompteurVehicules());

        // 5. Tableau de 3 véhicules et affichage avec for-each (toString())
        System.out.println("\n--- Flotte (for-each) ---");
        Vehicule[] flotte = { v1, v2, v3 };
        for (Vehicule v : flotte) {
            System.out.println(v);
        }
    }
}