package Controllers;

import Models.Cours;
import Models.Professeur;
import java.util.List;

/**
 * Interface du contrôleur de gestion des cours
 * Définit le contrat pour la gestion des cours
 */
public interface ICoursController {
    
    /**
     * Récupère tous les cours d'un professeur
     * @param professeur Le professeur
     * @return La liste de tous ses cours
     */
    List<Cours> getCoursProfesseur(Professeur professeur);
    
    /**
     * Récupère les cours du jour pour un professeur
     * @param professeur Le professeur
     * @return La liste des cours du jour
     */
    List<Cours> getCoursDuJour(Professeur professeur);
    
    /**
     * Récupère un cours par son ID
     * @param idCours L'identifiant du cours
     * @return Le cours correspondant, null si non trouvé
     */
    Cours getCoursParId(String idCours);
    
    /**
     * Récupère les cours d'un professeur pour un jour spécifique
     * @param professeur Le professeur
     * @param jour Le jour de la semaine (ex: "Lundi", "Mardi")
     * @return La liste des cours pour ce jour
     */
    List<Cours> getCoursParJour(Professeur professeur, String jour);
}
