package clients;

public class Particulier extends Client{

    private boolean estAssurePlusUnAn;

    @Override
    public double calculerRemise(){
        return 0.05;
    }

    @Override
    public String toString(){
        String res = super.toString();
        return res + " | Assuré depuis plus d'un an : " + (estAssurePlusUnAn ? "oui" : "non");
    }

    public boolean isEstAssurePlusUnAn(){return estAssurePlusUnAn;}

    public void setEstAssurePlusUnAn(boolean estAssurePlusUnAn){
        this.estAssurePlusUnAn = estAssurePlusUnAn;
    }

    public Particulier(){
        super();
        System.out.println("Constructeur par défaut Particulier appelé");
    }

    public Particulier(String nom, String prenom, String numeroPermis, String telephone, int anneeNaissance, boolean estAssurePlusUnAn) {
        super(nom, prenom, numeroPermis, telephone, anneeNaissance);
        this.estAssurePlusUnAn = estAssurePlusUnAn;
        System.out.println("Constructeur Particulier appelé");
    }
}


