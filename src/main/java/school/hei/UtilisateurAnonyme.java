package school.hei;

public class UtilisateurAnonyme implements Utilisateur {
    private String id;
    public UtilisateurAnonyme(String id) {
        this.id = id;
    }

    @Override
    public String getIdentifiant() {
        return id;
    }

    @Override
    public void afficherInfos() {
        System.out.println("Id: " + id);
    }
}
