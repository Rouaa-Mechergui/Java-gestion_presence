package Controllers;

import Models.Professeur;
import java.util.HashMap;
import java.util.Map;

public class MockAuthController implements IAuthController {

    private final Map<String, ProfData> database = new HashMap<>();
    private String currentLogin = null;

    public void setCurrentLogin(String login) {
        this.currentLogin = normalizeLogin(login);
    }

    private String normalizeLogin(String login) {
        return (login == null) ? "" : login.trim().toLowerCase();
    }

    private static class ProfData {
        Professeur professeur;
        String empreinte;

        ProfData(Professeur prof, String empreinte) {
            this.professeur = prof;
            this.empreinte = empreinte;
        }
    }

    public MockAuthController() {
        database.put("ahmed.moussa", new ProfData(
                // ✅ Email corrigé
                new Professeur("P001", "Moussa", "Ahmed", "ahmed.moussa", "ahmed.moussa@ihec.ucar.tn"),
                "FP_AHMED_12345"
        ));

        database.put("fatma.benali", new ProfData(
                new Professeur("P002", "Ben Ali", "Fatma", "fatma.benali", "fatma.benali@university.tn"),
                "FP_FATMA_67890"
        ));

        database.put("mohamed.trabelsi", new ProfData(
                new Professeur("P003", "Trabelsi", "Mohamed", "mohamed.trabelsi", "mohamed.trabelsi@university.tn"),
                "FP_MOHAMED_11223"
        ));

        database.put("maroua.laabidi", new ProfData(
                new Professeur("P004", "Laabidi", "Maroua", "maroua.laabidi", "maroua.laabidi@university.tn"),
                "FP_MAROUA_44556"
        ));

        database.put("jihen.tounsi", new ProfData(
                new Professeur("P005", "Tounsi", "Jihen", "jihen.tounsi", "jihen.tounsi@university.tn"),
                "FP_JIHEN_77889"
        ));

        System.out.println("✅ MockAuthController initialisé");
        System.out.println("📝 Professeurs disponibles:");
        database.keySet().stream().sorted().forEach(k -> System.out.println("   - " + k));
    }

    @Override
    public Professeur authenticate(String login, String empreinte) {
        System.out.println("🔐 Tentative d'authentification...");
        System.out.println("   Login: " + login);

        try { Thread.sleep(800); } catch (InterruptedException e) { e.printStackTrace(); }

        String key = normalizeLogin(login);

        if (!database.containsKey(key)) {
            System.out.println("❌ Login introuvable");
            return null;
        }

        ProfData data = database.get(key);

        if (data.empreinte.equals(empreinte)) {
            System.out.println("✅ Authentification réussie!");
            System.out.println("   Professeur: " + data.professeur.getNomComplet());
            return data.professeur;
        } else {
            System.out.println("❌ Empreinte incorrecte");
            return null;
        }
    }

    @Override
    public String scanFingerprint() {
        try { Thread.sleep(800); } catch (InterruptedException e) { e.printStackTrace(); }

        if (currentLogin != null && database.containsKey(currentLogin)) {
            return database.get(currentLogin).empreinte;
        }

        return "FP_AHMED_12345";
    }

    @Override
    public boolean verifyFingerprint(String login, String empreinte) {
        String key = normalizeLogin(login);
        if (!database.containsKey(key)) {
            return false;
        }
        return database.get(key).empreinte.equals(empreinte);
    }

    public void displayAvailableProfessors() {
        System.out.println("\n📋 Liste des professeurs dans la base:");
        System.out.println("═".repeat(60));
        for (Map.Entry<String, ProfData> entry : database.entrySet()) {
            ProfData data = entry.getValue();
            System.out.println("Login: " + entry.getKey());
            System.out.println("  Nom: " + data.professeur.getNomComplet());
            System.out.println("  Email: " + data.professeur.getEmail());
            System.out.println("  Empreinte: " + data.empreinte);
            System.out.println();
        }
        System.out.println("═".repeat(60));
    }

    public void addTestProfessor(String login, String nom, String prenom, String email, String empreinte) {
        String key = normalizeLogin(login);
        String id = "P" + String.format("%03d", database.size() + 1);
        database.put(key, new ProfData(
                new Professeur(id, nom, prenom, key, email),
                empreinte
        ));
        System.out.println("✅ Professeur ajouté: " + key);
    }
}
