package Models;

import java.util.Objects;

/**
 * Classe représentant un étudiant
 */
public class Etudiant {

    private String id;             // identifiant interne (ex: "E1")
    private String nom;            // nom de famille
    private String prenom;         // prénom
    private String fingerprintId;  // identifiant d'empreinte simulé (ex: "FP001")
    private String email;          // optionnel
    private String matricule;      // optionnel (num étudiant)

    private Groupe groupe;         // optionnel (si tu veux relier directement l'étudiant à un groupe)

    // Constructeur minimal (utile pour le mock scanner)
    public Etudiant(String id, String nom, String prenom, String fingerprintId) {
        this.id = id;
        this.nom = nom;
        this.prenom = prenom;
        this.fingerprintId = fingerprintId;
    }

    // Constructeur complet (optionnel)
    public Etudiant(String id, String nom, String prenom, String fingerprintId,
                    String email, String matricule, Groupe groupe) {
        this.id = id;
        this.nom = nom;
        this.prenom = prenom;
        this.fingerprintId = fingerprintId;
        this.email = email;
        this.matricule = matricule;
        this.groupe = groupe;
    }

    // Getters
    public String getId() { return id; }
    public String getNom() { return nom; }
    public String getPrenom() { return prenom; }
    public String getFingerprintId() { return fingerprintId; }
    public String getEmail() { return email; }
    public String getMatricule() { return matricule; }
    public Groupe getGroupe() { return groupe; }

    public String getNomComplet() {
        return prenom + " " + nom;
    }

    // Setters
    public void setId(String id) { this.id = id; }
    public void setNom(String nom) { this.nom = nom; }
    public void setPrenom(String prenom) { this.prenom = prenom; }
    public void setFingerprintId(String fingerprintId) { this.fingerprintId = fingerprintId; }
    public void setEmail(String email) { this.email = email; }
    public void setMatricule(String matricule) { this.matricule = matricule; }
    public void setGroupe(Groupe groupe) { this.groupe = groupe; }

    @Override
    public String toString() {
        return getNomComplet() + " [" + id + "]";
    }

    // Pratique pour Map/Set (ici basé sur id, car tu le fixes toi-même en mémoire)
    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof Etudiant)) return false;
        Etudiant etudiant = (Etudiant) o;
        return Objects.equals(id, etudiant.id);
    }

    @Override
    public int hashCode() {
        return Objects.hash(id);
    }
}
