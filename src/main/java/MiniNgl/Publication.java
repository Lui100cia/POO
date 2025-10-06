package MiniNgl;

import java.util.ArrayList;
import java.util.List;

public class Publication {
    private String identifiant;
    private Utilisateur createur;
    private List<Message> messages;

    public Publication(String identifiant, Utilisateur createur) {
        this.identifiant = identifiant;
        this.createur = createur;
        this.messages = new ArrayList<>();
    }

    public void ajouterMessage(Message message) {
        messages.add(message);
    }


    public void afficherAuteursMessages() {
        for (Message m : messages) {
            m.getAuteur().afficherInfos();
        }
    }
}