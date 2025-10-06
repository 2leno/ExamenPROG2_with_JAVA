package school.hei;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

public class Publication {
    private String id;
    private Utilisateur proprietaire;
    private List<Message> messages;

    public Publication(String id, Utilisateur proprietaire) {
        this.id = id;
        this.proprietaire = proprietaire;
        this.messages = new ArrayList<>();
    }

    public String getId() { return id; }
    public Utilisateur getProprietaire() { return proprietaire; }
    public List<Message> getMessages() { return messages; }

    public void ajouterMessage(Message message) {
        messages.add(message);
    }

    public void afficherAuteurs() {
        Set<Utilisateur> auteursUniques = new HashSet<>();
        auteursUniques.add(proprietaire);
        for (Message message : messages) {
            auteursUniques.add(message.getAuteur());
        }

        for (Utilisateur auteur : auteursUniques) {
            auteur.afficherInfos();
        }
    }

}