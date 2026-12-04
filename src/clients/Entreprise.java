package clients;

/**
 * Client professionnel. Il a droit à 10 % de remise.
 */
public class Entreprise extends Client{

    private String raisonSociale;
    private String siret;

    /**
     * Retourne la raison sociale de l'entreprise.
     *
     * @return la raison sociale de l'entreprise
     */
    public String getRaisonSociale() {
        return raisonSociale;
    }

    /**
     * Retourne le numéro SIRET de l'entreprise.
     *
     * @return le numéro SIRET de l'entreprise
     */
    public String getSiret() {
        return siret;
    }

    /**
     * Change la raison sociale.
     *
     * @param raisonSociale la nouvelle raison sociale
     */
    public void setRaisonSociale(String raisonSociale){
        this.raisonSociale = raisonSociale;
    }

    /**
     * Donne la remise d'une entreprise.
     *
     * @return 0.10, soit 10 %
     */
    @Override
    public double calculerRemise(){
        return 0.10;
    }

    /**
     * Retourne les informations du client, puis la raison sociale et le SIRET.
     *
     * @return les informations du client, puis la raison sociale et le SIRET
     */
    @Override
    public String toString(){
        String res = super.toString();
        return res + " | Raison sociale : " + raisonSociale + " | Numéro SIRET : " + siret;
    }

    /**
     * Crée une entreprise par défaut : raison sociale et SIRET à "N/A".
     */
    public Entreprise(){
        super();
        this.raisonSociale = "N/A";
        this.siret = "N/A";
        System.out.println("Constructeur par défaut Entreprise appelé");
    }

    /**
     * Crée une entreprise avec toutes ses informations.
     *
     * @param nom            le nom du contact
     * @param prenom         le prénom du contact
     * @param numeroPermis   le numéro de permis du contact
     * @param telephone      le numéro de téléphone
     * @param anneeNaissance l'année de naissance du contact
     * @param raisonSociale  la raison sociale
     * @param siret          le numéro SIRET
     */
    public Entreprise(String nom, String prenom, String numeroPermis, String telephone, int anneeNaissance, String raisonSociale, String siret) {
        super(nom, prenom, numeroPermis, telephone, anneeNaissance);
        this.raisonSociale = raisonSociale;
        this.siret = siret;
        System.out.println("Constructeur Entreprise appelé");
    }

}
