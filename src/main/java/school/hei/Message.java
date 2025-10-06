package school.hei;

import java.time.LocalDateTime;

public class Message {
    private String texte;
    private LocalDateTime creation;
    private StatusDuMessage statut;
    private Utilisateur auteur;

    public Message(String texte, StatusDuMessage statut, Utilisateur auteur) {
        this.texte = texte;
        this.creation = LocalDateTime.now();
        this.statut = statut;
        this.auteur = auteur;
    }

    public String getTexte() {
        return texte;
    }

    public LocalDateTime getCreation() {
        return creation;
    }

    public StatusDuMessage getStatut() {
        return statut;
    }

    public Utilisateur getAuteur() {
        return auteur;
    }
}



