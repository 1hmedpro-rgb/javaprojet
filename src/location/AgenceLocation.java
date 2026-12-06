package location;

import clients.Client;
import interfaces.Maintenable;
import vehicules.EtatVehicule;
import vehicules.Moto;
import vehicules.Utilitaire;
import vehicules.Vehicule;
import vehicules.VehiculeLuxe;
import vehicules.Voiture;

/**
 * Agence de location. Elle gère la flotte de véhicules, les clients et les contrats
 * dans des tableaux de taille fixe.
 */
public class AgenceLocation {

    private Vehicule[] flotte;
    private Client[] clients;
    private ContratLocation[] contrats;
    private int nbVehicules, nbClients, nbContrats;

    /**
     * Crée une agence vide.
     *
     * @param capV  le nombre maximum de véhicules
     * @param capC  le nombre maximum de clients
     * @param capCo le nombre maximum de contrats
     */
    public AgenceLocation(int capV, int capC, int capCo){
        this.flotte = new Vehicule[capV];
        this.clients = new Client[capC];
        this.contrats = new ContratLocation[capCo];
        this.nbVehicules = 0;
        this.nbClients = 0;
        this.nbContrats = 0;
    }

    /**
     * Cherche un véhicule de la flotte par son immatriculation, sans tenir compte des majuscules.
     *
     * @param immat l'immatriculation recherchée
     * @return le véhicule trouvé, ou null
     */
    public Vehicule rechercherParImmatriculation(String immat){
        if (immat == null) return null;
        for (int i = 0; i < nbVehicules; i++) {
            if (immat.equalsIgnoreCase(flotte[i].getImmat())) {
                return flotte[i];
            }
        }
        return null;
    }

    /**
     * Affiche les véhicules disponibles à la location.
     */
    public void afficherVehiculesDisponibles(){
        int nb = 0;
        System.out.println("=== Véhicules disponibles ===");
        for (int i = 0; i < nbVehicules; i++) {
            if (flotte[i].estDisponiblePourReservation()) {
                System.out.println(flotte[i]);
                nb++;
            }
        }
        if (nb == 0) {
            System.out.println("Aucun véhicule disponible.");
        }
    }

    /**
     * Crée un contrat de location si le véhicule est disponible.
     *
     * @param c         le client
     * @param v         le véhicule à louer
     * @param dateDebut le jour de début, de 1 à 365
     * @param duree     la durée en jours
     * @return le contrat créé, ou null si la location est refusée
     */
    public ContratLocation louerVehicule(Client c, Vehicule v, int dateDebut, int duree){
        if (c == null || v == null) {
            System.out.println("Erreur : client ou véhicule inexistant.");
            return null;
        }
        if (!v.estDisponiblePourReservation()) {
            System.out.println("Erreur : le véhicule " + v.getImmat() + " n'est pas disponible (état : " + v.getEtat() + ").");
            return null;
        }
        if (dateDebut < 1 || dateDebut > 365 || duree <= 0) {
            System.out.println("Erreur : date de début (1 à 365) ou durée invalide.");
            return null;
        }
        if (nbContrats >= contrats.length) {
            System.out.println("Erreur : nombre maximum de contrats atteint.");
            return null;
        }
        ContratLocation contrat = new ContratLocation(c, v, dateDebut, duree);
        contrats[nbContrats] = contrat;
        nbContrats++;
        System.out.println("Contrat créé pour le véhicule " + v.getImmat() + ".");
        return contrat;
    }

    /**
     * Affiche le chiffre d'affaires des contrats clôturés, le taux d'occupation
     * et le nombre de véhicules à réviser.
     */
    public void afficherStatistiques(){
        double chiffreAffaires = 0;
        for (int i = 0; i < nbContrats; i++) {
            if (contrats[i].isCloture()) {
                chiffreAffaires += contrats[i].calculerMontantTotal();
            }
        }

        int nbLoues = 0;
        int nbAReviser = 0;
        for (int i = 0; i < nbVehicules; i++) {
            if (flotte[i].getEtat() == EtatVehicule.LOUE) {
                nbLoues++;
            }
            if (flotte[i] instanceof Maintenable m && m.necessiteEntretien()) {
                nbAReviser++;
            }
        }
        double tauxOccupation = (nbVehicules == 0) ? 0 : (nbLoues * 100.0 / nbVehicules);

        System.out.println("=== Statistiques de l'agence ===");
        System.out.printf("Chiffre d'affaires : %.2f %s%n", chiffreAffaires, "EUR");
        System.out.printf("Taux d'occupation : %.1f %% (%d sur %d)%n", tauxOccupation, nbLoues, nbVehicules);
        System.out.println("Véhicules à réviser : " + nbAReviser);
    }

    /**
     * Affiche le nombre de véhicules de chaque catégorie.
     */
    public void compterVehiculesParCategorie(){
        int nbMotos = 0, nbUtilitaires = 0, nbVoitures = 0, nbLuxe = 0;
        for (int i = 0; i < nbVehicules; i++) {
            // VehiculeLuxe est testé avant Voiture, car une VehiculeLuxe est aussi une Voiture
            if (flotte[i] instanceof VehiculeLuxe) {
                nbLuxe++;
            } else if (flotte[i] instanceof Voiture) {
                nbVoitures++;
            } else if (flotte[i] instanceof Moto) {
                nbMotos++;
            } else if (flotte[i] instanceof Utilitaire) {
                nbUtilitaires++;
            }
        }
        System.out.println("=== Véhicules par catégorie ===");
        System.out.println("Voitures : " + nbVoitures);
        System.out.println("Véhicules de luxe : " + nbLuxe);
        System.out.println("Motos : " + nbMotos);
        System.out.println("Utilitaires : " + nbUtilitaires);
    }

    /**
     * Ajoute un véhicule à la flotte.
     * Refuse le véhicule si la flotte est pleine ou si son immatriculation existe déjà.
     *
     * @param v le véhicule à ajouter
     * @return true si le véhicule a été ajouté
     */
    public boolean ajouterVehicule(Vehicule v){
        if (v == null) {
            System.out.println("Erreur : véhicule inexistant.");
            return false;
        }
        if (nbVehicules >= flotte.length) {
            System.out.println("Erreur : la flotte est pleine.");
            return false;
        }
        if (rechercherParImmatriculation(v.getImmat()) != null) {
            System.out.println("Erreur : un véhicule immatriculé " + v.getImmat() + " existe déjà.");
            return false;
        }
        flotte[nbVehicules] = v;
        nbVehicules++;
        return true;
    }

    /**
     * Ajoute un client.
     * Refuse le client si le tableau est plein ou si son numéro de permis existe déjà.
     *
     * @param c le client à ajouter
     * @return true si le client a été ajouté
     */
    public boolean ajouterClient(Client c){
        if (c == null) {
            System.out.println("Erreur : client inexistant.");
            return false;
        }
        if (nbClients >= clients.length) {
            System.out.println("Erreur : le nombre maximum de clients est atteint.");
            return false;
        }
        if (rechercherClientParPermis(c.getNumeroPermis()) != null) {
            System.out.println("Erreur : un client avec le permis " + c.getNumeroPermis() + " existe déjà.");
            return false;
        }
        clients[nbClients] = c;
        nbClients++;
        return true;
    }

    /**
     * Cherche un client par son numéro de permis, sans tenir compte des majuscules.
     *
     * @param numeroPermis le numéro de permis recherché
     * @return le client trouvé, ou null
     */
    public Client rechercherClientParPermis(String numeroPermis){
        if (numeroPermis == null) return null;
        for (int i = 0; i < nbClients; i++) {
            if (numeroPermis.equalsIgnoreCase(clients[i].getNumeroPermis())) {
                return clients[i];
            }
        }
        return null;
    }

    /**
     * Clôture le contrat en cours du véhicule, qui redevient disponible.
     *
     * @param immat l'immatriculation du véhicule rendu
     * @return true si un contrat en cours a été clôturé
     */
    public boolean retournerVehicule(String immat){
        if (immat == null) return false;
        for (int i = 0; i < nbContrats; i++) {
            ContratLocation contrat = contrats[i];
            if (!contrat.isCloture() && immat.equalsIgnoreCase(contrat.getVehicule().getImmat())) {
                contrat.cloturerContrat();
                System.out.println("Véhicule " + immat + " retourné, contrat clôturé.");
                return true;
            }
        }
        System.out.println("Erreur : aucun contrat en cours pour le véhicule " + immat + ".");
        return false;
    }

    /**
     * Affiche tous les véhicules de la flotte.
     */
    public void afficherFlotte(){
        System.out.println("=== Flotte (" + nbVehicules + " véhicules) ===");
        if (nbVehicules == 0) {
            System.out.println("Aucun véhicule.");
        }
        for (int i = 0; i < nbVehicules; i++) {
            System.out.println(flotte[i]);
        }
    }

    /**
     * Affiche les véhicules qui ont besoin d'un entretien.
     */
    public void afficherVehiculesAEntretenir(){
        int nb = 0;
        System.out.println("=== Véhicules nécessitant un entretien ===");
        for (int i = 0; i < nbVehicules; i++) {
            if (flotte[i] instanceof Maintenable m && m.necessiteEntretien()) {
                System.out.println(flotte[i]);
                nb++;
            }
        }
        if (nb == 0) { System.out.println("Aucun véhicule à entretenir"); }
    }

    /**
     * Effectue l'entretien d'un véhicule s'il est Maintenable.
     *
     * @param immat l'immatriculation du véhicule
     * @return true si l'entretien a été fait
     */
    public boolean effectuerEntretien(String immat) {
        Vehicule v = rechercherParImmatriculation(immat);
        if (v == null) {
            System.out.println("Erreur : véhicule " + immat + " introuvable.");
            return false;
        }
        if (!(v instanceof Maintenable m)) {
            System.out.println("Erreur : le véhicule " + immat + " n'est pas maintenable.");
            return false;
        }
        if (v.getEtat() == EtatVehicule.LOUE) {
            System.out.println("Erreur : impossible d'entretenir le véhicule " + immat + " car il est loué.");
            return false;
        }
        m.effectuerEntretien();
        System.out.println("Entretien effectué pour le véhicule " + immat + ".");
        return true;
    }

    /**
     * Affiche les véhicules regroupés selon leur catégorie (getCategorie()).
     */
    public void afficherCatalogueParCategorie(){
        System.out.println("=== Catalogue par catégorie ===");
        if (nbVehicules == 0) {
            System.out.println("Aucun véhicule.");
            return;
        }
        // Liste des catégories déjà affichées, pour ne traiter chaque catégorie qu'une fois
        String[] categoriesVues = new String[nbVehicules];
        int nbCategories = 0;
        for (int i = 0; i < nbVehicules; i++) {
            String categorie = flotte[i].getCategorie();
            boolean dejaVue = false;
            for (int k = 0; k < nbCategories; k++) {
                if (categoriesVues[k].equals(categorie)) {
                    dejaVue = true;
                }
            }
            if (!dejaVue) {
                categoriesVues[nbCategories] = categorie;
                nbCategories++;
                System.out.println("-- " + categorie + " --");
                for (int j = i; j < nbVehicules; j++) {
                    if (flotte[j].getCategorie().equals(categorie)) {
                        System.out.println(flotte[j]);
                    }
                }
            }
        }
    }

    /**
     * Affiche tous les contrats d'un client.
     *
     * @param numeroPermis le numéro de permis du client
     */
    public void afficherHistoriqueClient(String numeroPermis){
        System.out.println("=== Historique du client " + numeroPermis + " ===");
        int nb = 0;
        for (int i = 0; i < nbContrats; i++) {
            if (contrats[i].getClient().getNumeroPermis().equalsIgnoreCase(numeroPermis)) {
                System.out.println(contrats[i]);
                nb++;
            }
        }
        if (nb == 0) {
            System.out.println("Aucun contrat pour ce client.");
        }
    }

    /**
     * Retourne un résumé de l'agence.
     *
     * @return le nombre de véhicules, de clients et de contrats
     */
    @Override
    public String toString() {
        return "Agence : " + nbVehicules + " véhicules, " + nbClients + " clients, " + nbContrats + " contrats";
    }
}
