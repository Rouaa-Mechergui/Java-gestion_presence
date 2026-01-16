package application;

import Models.*;

import java.time.LocalDate;
import java.time.format.TextStyle;
import java.util.Locale;

public class DemoData {

    public static void init() {
        DataStore ds = DataStore.getInstance();
        if (!ds.getProfs().isEmpty()) return;

        // ✅ Email corrigé
        Professeur p = new Professeur(
                "P001",
                "Ahmed",
                "Moussa",
                "ahmed.moussa",
                "FP-PROF-001",
                "ahmed.moussa@ihec.ucar.tn"
        );
        ds.getProfs().add(p);

        Groupe bi1 = new Groupe("BI1", "BI1", "BI", 45);
        Groupe bi2 = new Groupe("BI2", "BI2", "BI", 45);
        Groupe bi3 = new Groupe("BI3", "BI3", "BI", 45);
        Groupe bi4 = new Groupe("BI4", "BI4", "BI", 45);

        String jourSysteme = LocalDate.now()
                .getDayOfWeek()
                .getDisplayName(TextStyle.FULL, Locale.FRENCH);

        ds.getCours().add(new Cours("C1", "Programmation Java", bi1, p, "08:30 - 10:00", 90, "B12", 45, jourSysteme));
        ds.getCours().add(new Cours("C2", "Base de Données", bi2, p, "10:15 - 11:45", 90, "B14", 45, jourSysteme));
        ds.getCours().add(new Cours("C3", "Réseaux", bi3, p, "12:00 - 13:30", 90, "A03", 45, jourSysteme));
        ds.getCours().add(new Cours("C4", "Systèmes d'exploitation", bi4, p, "14:00 - 15:30", 90, "A05", 45, jourSysteme));
        ds.getCours().add(new Cours("C5", "Génie logiciel", bi1, p, "15:45 - 17:15", 90, "C02", 45, jourSysteme));
        ds.getCours().add(new Cours(
                "C6",
                "Conception OO",
                java.util.List.of(bi1, bi3),
                p,
                "17:30 - 19:00",
                90,
                "B20",
                90,  // total (BI1+BI3) si tu veux cumuler
                jourSysteme
        ));


        ds.getEtudiants().add(new Etudiant("E1", "Mechergui", "Rouaa", "FP001"));
        ds.getEtudiants().add(new Etudiant("E2", "Abid", "Ahmed", "FP002"));
        ds.getEtudiants().add(new Etudiant("E3", "Saidi", "Beya", "FP003"));
    }
}
