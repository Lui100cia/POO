package MiniNgl;

import java.time.LocalDateTime;

public class Message {
    private String texte;
    private LocalDateTime dateCreation;
    private boolean confidentiel;
    private Utilisateur auteur;

    public Message(String texte, boolean confidentiel, Utilisateur auteur) {
        this.texte = texte;
        this.confidentiel = confidentiel;
        this.auteur = auteur;
        this.dateCreation = LocalDateTime.now();
    }

    public Utilisateur getAuteur() {
        return auteur;
    }

    public String getTexte() {
        return texte;
    }

    public boolean isConfidentiel() {
        return confidentiel;
    }

    public LocalDateTime getDateCreation() {
        return dateCreation;
    }
}
