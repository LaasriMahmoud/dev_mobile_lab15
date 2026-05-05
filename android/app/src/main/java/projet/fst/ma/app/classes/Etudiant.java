package projet.fst.ma.app.classes;

/**
 * Classe métier représentant un Étudiant.
 */
public class Etudiant {
    private int id;
    private String nom;
    private String prenom;

    /**
     * Constructeur utilisé pour la création d'un nouvel étudiant (sans ID).
     */
    public Etudiant(String nom, String prenom) {
        this.nom = nom;
        this.prenom = prenom;
    }

    /**
     * Constructeur vide requis pour la reconstruction d'objets depuis la base SQLite.
     */
    public Etudiant() { }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getNom() {
        return nom;
    }

    public void setNom(String nom) {
        this.nom = nom;
    }

    public String getPrenom() {
        return prenom;
    }

    public void setPrenom(String prenom) {
        this.prenom = prenom;
    }
}
