package dao;

import beans.Tache;
import java.util.Date;
import java.util.List;

public interface TacheService extends IDao<Tache> {
    /**
     * Récupère les tâches dont le prix est supérieur à un montant donné
     * 
     * @param prix Prix minimum
     * @return Liste des tâches
     */
    List<Tache> getTachesPrixSuperieur(double prix);

    /**
     * Récupère les tâches réalisées entre deux dates
     * 
     * @param start Date de début
     * @param end   Date de fin
     * @return Liste des tâches
     */
    List<Tache> getTachesEntreDates(Date start, Date end);
}
