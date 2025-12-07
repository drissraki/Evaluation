package dao;

import beans.Projet;
import java.util.Date;
import java.util.List;

public interface ProjetService extends IDao<Projet> {
    /**
     * Affiche la liste des tâches réalisées pour un projet avec les détails des
     * employés
     * 
     * @param projetId ID du projet
     */
    void afficherListeTachesAvecEmployes(Long projetId);
}
