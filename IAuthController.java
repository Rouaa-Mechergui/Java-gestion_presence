package Controllers;

import Models.Professeur;

/**
 * Interface du contrôleur d'authentification
 * Contrat entre la Vue et la Logique Métier
 * 
 * Cette interface définit les méthodes que TOUS les contrôleurs
 * d'authentification doivent implémenter (Mock ou Réel)
 */
public interface IAuthController {
    
    /**
     * Authentifie un professeur avec son login et son empreinte
     * @param login Le login du professeur
     * @param empreinte L'empreinte digitale scannée
     * @return Le professeur si authentification réussie, null sinon
     */
    Professeur authenticate(String login, String empreinte);
    
    /**
     * Simule le scan d'une empreinte digitale
     * @return L'empreinte scannée sous forme de chaîne
     */
    String scanFingerprint();
    
    /**
     * Vérifie si l'empreinte correspond au professeur
     * @param login Le login du professeur
     * @param empreinte L'empreinte à vérifier
     * @return true si l'empreinte correspond, false sinon
     */
    boolean verifyFingerprint(String login, String empreinte);
}