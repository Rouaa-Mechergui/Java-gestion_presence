package Models;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.time.format.TextStyle;
import java.util.Locale;

/**
 * Classe utilitaire pour gérer l'emploi du temps
 */
public class EmploiDuTemps {
    
    /**
     * Obtient le jour actuel de la semaine en français
     * @return Le nom du jour (ex: "Lundi", "Mardi", etc.)
     */
    public static String getJourActuel() {
        LocalDate today = LocalDate.now();
        return today.getDayOfWeek().getDisplayName(TextStyle.FULL, Locale.FRENCH);
    }
    
    /**
     * Obtient la date actuelle formatée
     * @return La date formatée (ex: "Jeudi 12 Décembre 2025")
     */
    public static String getDateFormatee() {
        LocalDate today = LocalDate.now();
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("EEEE dd MMMM yyyy", Locale.FRENCH);
        String dateFormatee = today.format(formatter);
        // Mettre la première lettre en majuscule
        return dateFormatee.substring(0, 1).toUpperCase() + dateFormatee.substring(1);
    }
    
    /**
     * Obtient juste la date courte
     * @return La date formatée (ex: "12/12/2025")
     */
    public static String getDateCourte() {
        LocalDate today = LocalDate.now();
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd/MM/yyyy");
        return today.format(formatter);
    }
    
    /**
     * Vérifie si un cours est aujourd'hui
     * @param jourCours Le jour du cours (ex: "Jeudi")
     * @return true si le cours est aujourd'hui
     */
    public static boolean estAujourdhui(String jourCours) {
        String jourActuel = getJourActuel();
        return jourActuel.equalsIgnoreCase(jourCours);
    }
}
