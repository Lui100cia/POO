package MiniNgl;

public class UtilisateurInscrit extends Utilisateur {
    private String prenom;
    private String nom;
    private String email;

    public UtilisateurInscrit(String identifiant, String prenom, String nom, String email) {
        super(identifiant);
        this.prenom = prenom;
        this.nom = nom;
        this.email = email;
    }

    @Override
    public void afficherInfos() {
        System.out.println( identifiant + " " + nom + " " + prenom + "  " + email);
    }
}
