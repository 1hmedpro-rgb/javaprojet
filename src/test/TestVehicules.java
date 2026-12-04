package test;

import java.util.Scanner;
import vehicules.Vehicule;

public class TestVehicules {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        // Constructeur par défaut
        Vehicule v1 = new Vehicule();
        System.out.println("Véhicule 1 (constructeur par défaut)");
        v1.afficherInfos();

        // Saisie clavier de la marque et du modèle avant instanciation
        System.out.print("\nEntrez la marque du véhicule : ");
        String marque = scanner.nextLine();
        System.out.print("Entrez le modèle du véhicule : ");
        String modele = scanner.nextLine();

        // Constructeur d'initialisation
        Vehicule v2 = new Vehicule("AB-123-CD", marque, modele, 45.0);
        System.out.println("\nVéhicule 2 (avant trajet de 250 km)");
        v2.afficherInfos();

        // Trajet de 250 km
        v2.rouler(250);
        System.out.println("\nVéhicule 2 (après trajet de 250 km)");
        v2.afficherInfos();

        // Constructeur de copie
        Vehicule v3 = new Vehicule(v2);
        System.out.println("\nVéhicule 3 (copie de Véhicule 2)");
        v3.afficherInfos();

        scanner.close();
    }
}