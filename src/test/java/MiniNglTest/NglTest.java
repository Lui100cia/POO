package MiniNglTest;

import MiniNgl.Message;
import MiniNgl.Publication;
import MiniNgl.UtilisateurAnonyme;
import MiniNgl.UtilisateurInscrit;
import org.junit.jupiter.api.Test;

public class NglTest {

        @Test
        public void testNgl() {
                UtilisateurInscrit u1 = new UtilisateurInscrit("u123", "Alice", "Durand", "alice@mail.com");
                UtilisateurAnonyme a1 = new UtilisateurAnonyme("anon456");

                Publication pub = new Publication("pub001", u1);

                Message m1 = new Message("Salut tout le monde", false, u1);
                Message m2 = new Message("Message secret", true, a1);
                Message m3 = new Message("Encore moi", false, a1);

                pub.ajouterMessage(m1);
                pub.ajouterMessage(m2);
                pub.ajouterMessage(m3);

                System.out.println("Auteurs des messages :");
                pub.afficherAuteursMessages();
        }

}



