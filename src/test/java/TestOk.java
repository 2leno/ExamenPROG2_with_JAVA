package school.hei;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

public class TestOk {

    private UtilisateurInscrit utilisateurInscrit;
    private UtilisateurAnonyme utilisateurAnonyme1;
    private UtilisateurAnonyme utilisateurAnonyme2;
    private Publication publication;

    @BeforeEach
    void setUp() {
        utilisateurInscrit = new UtilisateurInscrit("test1234", "Lucas", "Andrianina", "lucas@mail.shcool.com");
        utilisateurAnonyme1 = new UtilisateurAnonyme("leno27");
        utilisateurAnonyme2 = new UtilisateurAnonyme("leno27");
        publication = new Publication("pub", utilisateurInscrit);

        Message message1 = new Message("Premier message public",
                StatusDuMessage.nonConfidentiel, utilisateurInscrit);
        Message message2 = new Message("Message confidentiel anonyme",
                StatusDuMessage.confidentiel, utilisateurAnonyme1);
        Message message3 = new Message("Deuxième message anonyme",
                StatusDuMessage.nonConfidentiel, utilisateurAnonyme2);
    }

    @Test
    void testAjoutMessagesUtilisateursDifferents()

        publication.ajouterMessage(message1);
        publication.ajouterMessage(message2);
        publication.ajouterMessage(message3);

    }
}

