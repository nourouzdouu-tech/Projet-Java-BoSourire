package ma.Bosourire.dao.api.specificAPI;

import ma.Bosourire.model.Acte;
import ma.Bosourire.dao.api.exceptions.DaoException;
import ma.Bosourire.dao.api.IDao;

import java.util.List;

public interface ActRepo extends IDao<Acte, Long> {

    Acte findByLibelle(String libelle) throws DaoException;
    void setCategorieActRepo(CatégorieActeRepo categorieActeRepo);
    List<Acte> findByCategorie(Long categorieId) throws DaoException;
    void setInterventionMedécinRepo(InterventionMédecinRepo interventionMedecinRepo);

}