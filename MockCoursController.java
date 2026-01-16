package Controllers;

import Models.Cours;
import Models.Groupe;
import Models.Professeur;
import Models.EmploiDuTemps;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

/**
 * Mock du contrôleur de gestion des cours
 * Simule une base de données de cours pour les tests
 */
public class MockCoursController implements ICoursController {
    
    private Map<String, Cours> baseCours;
    private List<Groupe> groupes;
    
    public MockCoursController() {
        baseCours = new HashMap<>();
        groupes = new ArrayList<>();
        initialiserDonnees();
        System.out.println("✅ MockCoursController initialisé avec " + baseCours.size() + " cours");
    }
    
    /**
     * Initialise les données de test
     */
    private void initialiserDonnees() {
        // Créer des groupes
        Groupe l1A = new Groupe("G001", "L1 Informatique - Groupe A", "L1", 58);
        Groupe l2A = new Groupe("G002", "L2 Informatique - Groupe A", "L2", 45);
        Groupe l2B = new Groupe("G003", "L2 Informatique - Groupe B", "L2", 42);
        Groupe m1A = new Groupe("G004", "M1 Informatique - Groupe A", "M1", 35);
        Groupe m1B = new Groupe("G005", "M1 Informatique - Groupe B", "M1", 32);
        
        groupes.add(l1A);
        groupes.add(l2A);
        groupes.add(l2B);
        groupes.add(m1A);
        groupes.add(m1B);
        
        // Créer des cours pour Ahmed Moussa (P001)
        String jourActuel = EmploiDuTemps.getJourActuel();
        
        Cours c1 = new Cours("C001", "Programmation Java", l2A, null, "08:00 - 09:30", 90, "B105", 45, jourActuel);
        Cours c2 = new Cours("C002", "Base de Données", m1B, null, "10:00 - 11:30", 90, "C201", 32, jourActuel);
        Cours c3 = new Cours("C003", "Algorithmique Avancée", l1A, null, "14:00 - 15:30", 90, "A302", 58, jourActuel);
        
        // Cours d'autres jours (pour test)
        Cours c4 = new Cours("C004", "Structures de Données", l2B, null, "09:00 - 10:30", 90, "B203", 42, "Lundi");
        Cours c5 = new Cours("C005", "Intelligence Artificielle", m1A, null, "13:00 - 14:30", 90, "D105", 35, "Mardi");
        
        baseCours.put(c1.getId(), c1);
        baseCours.put(c2.getId(), c2);
        baseCours.put(c3.getId(), c3);
        baseCours.put(c4.getId(), c4);
        baseCours.put(c5.getId(), c5);
        
        // Créer des cours pour Fatma Ben Ali (P002)
        Cours c6 = new Cours("C006", "Réseaux Informatiques", m1A, null, "08:30 - 10:00", 90, "C105", 35, jourActuel);
        Cours c7 = new Cours("C007", "Systèmes d'Exploitation", l2A, null, "11:00 - 12:30", 90, "B301", 45, jourActuel);
        
        baseCours.put(c6.getId(), c6);
        baseCours.put(c7.getId(), c7);
        
        // Créer des cours pour Mohamed Trabelsi (P003)
        Cours c8 = new Cours("C008", "Développement Web", l2B, null, "09:00 - 10:30", 90, "A201", 42, jourActuel);
        Cours c9 = new Cours("C009", "Génie Logiciel", m1B, null, "14:00 - 15:30", 90, "D203", 32, jourActuel);
        
        baseCours.put(c8.getId(), c8);
        baseCours.put(c9.getId(), c9);
    }
    
    @Override
    public List<Cours> getCoursProfesseur(Professeur professeur) {
        System.out.println("📚 Récupération des cours pour: " + professeur.getNomComplet());
        
        // Dans un vrai système, on filtrerait par ID professeur
        // Pour le mock, on retourne tous les cours selon le professeur
        
        List<Cours> coursProf = new ArrayList<>();
        
        if (professeur.getId().equals("P001")) {
            // Ahmed Moussa
            coursProf.add(baseCours.get("C001"));
            coursProf.add(baseCours.get("C002"));
            coursProf.add(baseCours.get("C003"));
            coursProf.add(baseCours.get("C004"));
            coursProf.add(baseCours.get("C005"));
        } else if (professeur.getId().equals("P002")) {
            // Fatma Ben Ali
            coursProf.add(baseCours.get("C006"));
            coursProf.add(baseCours.get("C007"));
        } else if (professeur.getId().equals("P003")) {
            // Mohamed Trabelsi
            coursProf.add(baseCours.get("C008"));
            coursProf.add(baseCours.get("C009"));
        }
        
        System.out.println("✅ " + coursProf.size() + " cours trouvés");
        return coursProf;
    }
    
    @Override
    public List<Cours> getCoursDuJour(Professeur professeur) {
        System.out.println("📅 Récupération des cours du jour pour: " + professeur.getNomComplet());
        String jourActuel = EmploiDuTemps.getJourActuel();
        System.out.println("   Jour actuel: " + jourActuel);
        
        List<Cours> tousCours = getCoursProfesseur(professeur);
        List<Cours> coursDuJour = tousCours.stream()
            .filter(c -> c.getJourSemaine().equalsIgnoreCase(jourActuel))
            .collect(Collectors.toList());
        
        System.out.println("✅ " + coursDuJour.size() + " cours aujourd'hui");
        return coursDuJour;
    }
    
    @Override
    public Cours getCoursParId(String idCours) {
        System.out.println("🔍 Recherche du cours: " + idCours);
        Cours cours = baseCours.get(idCours);
        
        if (cours != null) {
            System.out.println("✅ Cours trouvé: " + cours.getNomMatiere());
        } else {
            System.out.println("❌ Cours non trouvé");
        }
        
        return cours;
    }
    
    @Override
    public List<Cours> getCoursParJour(Professeur professeur, String jour) {
        System.out.println("📅 Récupération des cours pour " + jour);
        
        List<Cours> tousCours = getCoursProfesseur(professeur);
        List<Cours> coursJour = tousCours.stream()
            .filter(c -> c.getJourSemaine().equalsIgnoreCase(jour))
            .collect(Collectors.toList());
        
        System.out.println("✅ " + coursJour.size() + " cours trouvés pour " + jour);
        return coursJour;
    }
}