package MiniNgl;

public class UtilisateurAnonyme extends Utilisateur {

    public UtilisateurAnonyme(String identifiant) {
        super(identifiant);
    }

    @Override
    public void afficherInfos() {
        System.out.println("Anonyme: " + identifiant );
    }
}
