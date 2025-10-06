package school.hei;

public class UtilisateurInscrit implements Utilisateur {
    private String id;
    private String nom;
    private String prenom;
    private String email;

    public UtilisateurInscrit(String id, String nom, String prenom, String email) {
        this.id = id;
        this.nom = nom;
        this.prenom = prenom;
        this.email = email;
    }

    public String getId() {
        return id;
    }

    public String getNom() {
        return nom;
    }

    public String getPrenom() {
        return prenom;
    }

    public String getEmail() {
        return email;
    }

    @Override
    public String getIdentifiant() {
        return id;
    }

    @Override
    public void afficherInfos() {
        System.out.println("Id: " + id + ", Nom: " + nom + ", Prénom: " + prenom + ", Email: " + email);
    }
}
