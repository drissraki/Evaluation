package dao;

import beans.Employe;
import java.util.Date;
import java.util.List;

public interface EmployeService extends IDao<Employe> {
    /**
     * Affiche la liste des tâches réalisées par un employé
     * 
     * @param employeId ID de l'employé
     */
    void afficherListeTaches(Long employeId);
}
