package test;

import vehicules.Vehicule;
import vehicules.Moto;
import vehicules.Utilitaire;
import vehicules.Voiture;
import vehicules.VehiculeLuxe;
import interfaces.Maintenable;

public class TestVehicules {
    public static void main(String[] args) {
        // 1. Remplacement de new Vehicule(...) par des sous-classes concrètes
        Vehicule v1 = new Voiture("AB-123-CD", "Renault", "Clio", 35.0, 5, "Essence", false);
        Vehicule v2 = new Voiture("AB-123-CD", "Peugeot", "208", 40.0, 5, "Essence", true);
        Vehicule v3 = new Moto("EF-456-GH", "Yamaha", "MT-07", 55.0, 689);
        Vehicule v4 = new Utilitaire("IJ-789-KL", "Renault", "Master", 75.0, 12.0, 1500.0);
        Vehicule v5 = new VehiculeLuxe("MN-012-OP", "Mercedes", "Classe S", 150.0,
                5, "Essence", true, true, 30.0);

        // 2. Test == vs equals() et hashCode() sur deux Voiture de même immatriculation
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

        // 5. Flotte polymorphe : tableau de Vehicule parcouru avec for-each (toString())
        System.out.println("\n--- Flotte polymorphe et tarifs sur 7 jours (for-each) ---");
        Vehicule[] flotte = { v1, v2, v3, v4, v5 };
        for (Vehicule v : flotte) {
            System.out.println(v);
            System.out.println(" Catégorie : " + v.getCategorie()
                    + " | Tarif 7j : " + v.calculerTarifLocation(7) + " EUR");
        }

        // 6. Filtrage des véhicules Maintenable nécessitant un entretien via instanceof
        v1.rouler(10500);
        v3.rouler(12000);
        v4.rouler(4000);

        System.out.println("\n--- Véhicules Maintenable nécessitant un entretien ---");
        for (Vehicule v : flotte) {
            if (v instanceof Maintenable m && m.necessiteEntretien()) {
                System.out.println("Entretien requis pour : " + v.getImmat() + " (" + v.getCategorie() + ")");
                m.effectuerEntretien();
            }
        }

        // 7. instanceof + downcast : appel de méthodes propres à chaque sous-classe
        System.out.println("\n--- instanceof et downcast : méthodes spécifiques ---");
        for (Vehicule v : flotte) {
            // VehiculeLuxe est aussi une Voiture : on le teste en premier
            if (v instanceof VehiculeLuxe) {
                VehiculeLuxe luxe = (VehiculeLuxe) v; // downcast
                System.out.println(luxe.getImmat() + " (luxe) chauffeur inclus : " + luxe.isChauffeurInclus()
                        + " | tarif total journalier : " + luxe.getTarifTotalJournalier() + " EUR");
            } else if (v instanceof Voiture) {
                Voiture voiture = (Voiture) v; // downcast
                System.out.println(voiture.getImmat() + " (voiture) places : " + voiture.getNombrePlaces()
                        + " | boite automatique : " + voiture.isBoiteAutomatique());
            } else if (v instanceof Moto) {
                Moto moto = (Moto) v; // downcast
                System.out.println(moto.getImmat() + " (moto) permis A2/A requis : "
                        + moto.necessitePermisA2ouA());
            } else if (v instanceof Utilitaire) {
                Utilitaire utilitaire = (Utilitaire) v; // downcast
                System.out.println(utilitaire.getImmat() + " (utilitaire) peut transporter 1000 kg : "
                        + utilitaire.peutTransporter(1000)
                        + " | peut transporter 2000 kg : " + utilitaire.peutTransporter(2000));
            }
        }
    }
}