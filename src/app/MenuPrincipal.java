package app;

import clients.Client;
import clients.Entreprise;
import clients.Particulier;
import location.AgenceLocation;
import vehicules.Moto;
import vehicules.Utilitaire;
import vehicules.Vehicule;
import vehicules.VehiculeLuxe;
import vehicules.Voiture;

import java.util.Scanner;

/**
 * Menu interactif de l'application AutoLoc Pro.
 */
public class MenuPrincipal {

    /**
     * Scanner partagé pour toutes les saisies clavier.
     */
    private static final Scanner sc = new Scanner(System.in);

    /**
     * Point d'entrée : pré-remplit l'agence puis affiche le menu jusqu'à l'option 0.
     *
     * @param args arguments de la ligne de commande (non utilisés)
     */
    public static void main(String[] args) {
        AgenceLocation agence = new AgenceLocation(50, 50, 100);
        remplirDonneesDemo(agence);
        System.out.println(agence);

        int choix;
        do {
            afficherMenu();
            choix = lireEntier("Votre choix : ");
            switch (choix) {
                case 1: ajouterVehicule(agence); break;
                case 2: ajouterClient(agence); break;
                case 3: louerVehicule(agence); break;
                case 4: retournerVehicule(agence); break;
                case 5: agence.afficherFlotte(); break;
                case 6: agence.afficherVehiculesDisponibles(); break;
                case 7: agence.afficherVehiculesAEntretenir(); break;
                case 8: effectuerEntretien(agence); break;
                case 9: agence.afficherStatistiques(); break;
                case 10: agence.afficherCatalogueParCategorie(); break;
                case 0: System.out.println("Au revoir !"); break;
                default: System.out.println("Choix invalide.");
            }
        } while (choix != 0);

        sc.close();
    }

    /**
     * Affiche les options du menu principal.
     */
    private static void afficherMenu() {
        System.out.println();
        System.out.println("========== AUTOLOC PRO ==========");
        System.out.println("1. Ajouter un véhicule");
        System.out.println("2. Ajouter un client");
        System.out.println("3. Louer un véhicule");
        System.out.println("4. Retourner un véhicule");
        System.out.println("5. Afficher la flotte complète");
        System.out.println("6. Afficher les véhicules disponibles");
        System.out.println("7. Afficher les véhicules à entretenir");
        System.out.println("8. Effectuer l'entretien d'un véhicule");
        System.out.println("9. Afficher les statistiques de l'agence");
        System.out.println("10. Afficher le catalogue par catégorie");
        System.out.println("0. Quitter");
    }

    // ---------- Saisies sécurisées ----------

    /**
     * Lit un entier au clavier en redemandant tant que la saisie est invalide.
     *
     * @param message message affiché à l'utilisateur
     * @return l'entier saisi
     */
    private static int lireEntier(String message) {
        System.out.print(message);
        while (!sc.hasNextInt()) {
            System.out.println("Saisie invalide, entrez un nombre entier.");
            sc.next();
            System.out.print(message);
        }
        int n = sc.nextInt();
        sc.nextLine();
        return n;
    }

    /**
     * Lit un nombre décimal au clavier en redemandant tant que la saisie est invalide.
     *
     * @param message message affiché à l'utilisateur
     * @return le nombre saisi
     */
    private static double lireDouble(String message) {
        System.out.print(message);
        while (!sc.hasNextDouble()) {
            System.out.println("Saisie invalide, entrez un nombre.");
            sc.next();
            System.out.print(message);
        }
        double d = sc.nextDouble();
        sc.nextLine();
        return d;
    }

    /**
     * Lit une ligne de texte au clavier.
     *
     * @param message message affiché à l'utilisateur
     * @return le texte saisi, sans espaces superflus
     */
    private static String lireTexte(String message) {
        System.out.print(message);
        return sc.nextLine().trim();
    }

    /**
     * Pose une question fermée (o/n) jusqu'à obtenir une réponse valide.
     *
     * @param message question posée
     * @return vrai si la réponse est "o"
     */
    private static boolean lireOuiNon(String message) {
        String rep;
        do {
            rep = lireTexte(message + " (o/n) : ");
        } while (!rep.equalsIgnoreCase("o") && !rep.equalsIgnoreCase("n"));
        return rep.equalsIgnoreCase("o");
    }

    // ---------- Options du menu ----------

    /**
     * Saisit et ajoute un véhicule (voiture, moto, utilitaire ou luxe) à l'agence.
     *
     * @param agence agence concernée
     */
    private static void ajouterVehicule(AgenceLocation agence) {
        System.out.println("Type : 1. Voiture  2. Moto  3. Utilitaire  4. Véhicule de luxe");
        int type = lireEntier("Type : ");
        if (type < 1 || type > 4) {
            System.out.println("Type invalide.");
            return;
        }
        String immat = lireTexte("Immatriculation : ");
        String marque = lireTexte("Marque : ");
        String modele = lireTexte("Modèle : ");
        double tarif = lireDouble("Tarif journalier : ");
        Vehicule v;
        switch (type) {
            case 1:
                v = new Voiture(immat, marque, modele, tarif,
                        lireEntier("Nombre de places : "),
                        lireTexte("Carburant : "),
                        lireOuiNon("Boite automatique ?"));
                break;
            case 2:
                v = new Moto(immat, marque, modele, tarif, lireEntier("Cylindrée (cm3) : "));
                break;
            case 3:
                v = new Utilitaire(immat, marque, modele, tarif,
                        lireDouble("Volume de chargement (m3) : "),
                        lireDouble("Capacité de charge (kg) : "));
                break;
            default:
                v = new VehiculeLuxe(immat, marque, modele, tarif,
                        lireEntier("Nombre de places : "),
                        lireTexte("Carburant : "),
                        lireOuiNon("Boite automatique ?"),
                        lireOuiNon("Chauffeur inclus ?"),
                        lireDouble("Assurance supplémentaire : "));
        }
        if (agence.ajouterVehicule(v)) {
            System.out.println("Véhicule ajouté.");
        } else {
            System.out.println("Ajout refusé (doublon ou flotte pleine).");
        }
    }

    /**
     * Saisit et ajoute un client (particulier ou entreprise) à l'agence.
     *
     * @param agence agence concernée
     */
    private static void ajouterClient(AgenceLocation agence) {
        System.out.println("Type : 1. Particulier  2. Entreprise");
        int type = lireEntier("Type : ");
        if (type != 1 && type != 2) {
            System.out.println("Type invalide.");
            return;
        }
        String nom = lireTexte("Nom : ");
        String prenom = lireTexte("Prénom : ");
        String permis = lireTexte("Numéro de permis : ");
        String tel = lireTexte("Téléphone : ");
        int annee = lireEntier("Année de naissance : ");
        Client c;
        if (type == 1) {
            c = new Particulier(nom, prenom, permis, tel, annee,
                    lireOuiNon("Assuré depuis plus d'un an ?"));
        } else {
            c = new Entreprise(nom, prenom, permis, tel, annee,
                    lireTexte("Raison sociale : "),
                    lireTexte("SIRET : "));
        }
        if (agence.ajouterClient(c)) {
            System.out.println("Client ajouté.");
        } else {
            System.out.println("Ajout refusé (doublon ou capacité atteinte).");
        }
    }

    /**
     * Loue un véhicule à un client identifié par son numéro de permis.
     *
     * @param agence agence concernée
     */
    private static void louerVehicule(AgenceLocation agence) {
        Client c = agence.rechercherClientParPermis(lireTexte("Numéro de permis du client : "));
        if (c == null) {
            System.out.println("Client introuvable.");
            return;
        }
        Vehicule v = agence.rechercherParImmatriculation(lireTexte("Immatriculation du véhicule : "));
        if (v == null) {
            System.out.println("Véhicule introuvable.");
            return;
        }
        int debut = lireEntier("Jour de début (1 à 365) : ");
        int duree = lireEntier("Durée (jours) : ");
        agence.louerVehicule(c, v, debut, duree);
    }

    /**
     * Enregistre le retour d'un véhicule identifié par son immatriculation.
     *
     * @param agence agence concernée
     */
    private static void retournerVehicule(AgenceLocation agence) {
        if (agence.retournerVehicule(lireTexte("Immatriculation du véhicule : "))) {
            System.out.println("Véhicule retourné.");
        } else {
            System.out.println("Retour impossible.");
        }
    }

    /**
     * Effectue l'entretien d'un véhicule identifié par son immatriculation.
     *
     * @param agence agence concernée
     */
    private static void effectuerEntretien(AgenceLocation agence) {
        if (agence.effectuerEntretien(lireTexte("Immatriculation du véhicule : "))) {
            System.out.println("Entretien effectué.");
        } else {
            System.out.println("Entretien impossible.");
        }
    }

    // ---------- Jeu de données de démonstration ----------

    /**
     * Pré-remplit l'agence avec des clients et des véhicules de démonstration.
     *
     * @param agence agence à remplir
     */
    private static void remplirDonneesDemo(AgenceLocation agence) {
        agence.ajouterClient(new Particulier("Dupont", "Jean", "P123", "0600000001", 1990, true));
        agence.ajouterClient(new Entreprise("Martin", "Sophie", "P456", "0600000002", 1985,
                "AutoPro SARL", "12345678900011"));

        Voiture voiture = new Voiture("AA-111-AA", "Peugeot", "308", 50.0, 5, "Diesel", true);
        Moto moto = new Moto("BB-222-BB", "Yamaha", "MT-07", 45.0, 700);
        Utilitaire utilitaire = new Utilitaire("CC-333-CC", "Renault", "Master", 80.0, 12.0, 1200.0);
        VehiculeLuxe luxe = new VehiculeLuxe("DD-444-DD", "Mercedes", "Classe S", 150.0,
                5, "Essence", true, true, 30.0);
        Voiture voitureAEntretenir = new Voiture("EE-555-EE", "Renault", "Clio", 35.0, 5, "Essence", false);
        voitureAEntretenir.setKilometrage(15000); // dépasse le seuil d'entretien (10000 km)

        agence.ajouterVehicule(voiture);
        agence.ajouterVehicule(moto);
        agence.ajouterVehicule(utilitaire);
        agence.ajouterVehicule(luxe);
        agence.ajouterVehicule(voitureAEntretenir);
    }
}