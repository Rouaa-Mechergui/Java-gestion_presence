package Models;

public class Professeur {
    private String id;
    private String nom;
    private String prenom;
    private String login;
    private String fingerprintId; // <-- AJOUT IMPORTANT
    private String email;
   


    // Constructeur (ancien) : si tu l'utilises encore quelque part
    public Professeur(String id, String nom, String prenom, String login, String email) {
        this(id, nom, prenom, login, null, email);
    }

    // Constructeur (nouveau) : compatible DemoData (avec empreinte)
    public Professeur(String id, String nom, String prenom, String login, String fingerprintId, String email) {
        this.id = id;
        this.nom = nom;
        this.prenom = prenom;
        this.login = login;
        this.fingerprintId = fingerprintId;
        this.email = email;
    }

    // Getters
    public String getId() { return id; }
    public String getNom() { return nom; }
    public String getPrenom() { return prenom; }
    public String getLogin() { return login; }
    public String getFingerprintId() { return fingerprintId; }
    public String getEmail() { return email; }

    public String getNomComplet() {
        return prenom + " " + nom;
    }

    // Setters
    public void setNom(String nom) { this.nom = nom; }
    public void setPrenom(String prenom) { this.prenom = prenom; }
    public void setEmail(String email) { this.email = email; }
    public void setFingerprintId(String fingerprintId) { this.fingerprintId = fingerprintId; }

    @Override
    public String toString() {
        return "Prof. " + getNomComplet() + " (" + login + ")";
    }
   

}
