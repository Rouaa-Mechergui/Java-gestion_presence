package Models;

import java.util.ArrayList;
import java.util.List;

public class DataStore {
    private static DataStore instance;

    private final List<Professeur> profs = new ArrayList<>();
    private final List<Cours> cours = new ArrayList<>();
    private final List<Etudiant> etudiants = new ArrayList<>();

    private DataStore() {}

    public static DataStore getInstance() {
        if (instance == null) instance = new DataStore();
        return instance;
    }

    public List<Professeur> getProfs() { return profs; }
    public List<Cours> getCours() { return cours; }
    public List<Etudiant> getEtudiants() { return etudiants; }
}

