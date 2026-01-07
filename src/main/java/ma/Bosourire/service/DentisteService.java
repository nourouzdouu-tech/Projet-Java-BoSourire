package ma.Bosourire.service;

import ma.Bosourire.dao.DentisteDAO;
import ma.Bosourire.model.Dentiste;

import java.util.List;

public class DentisteService {
    private DentisteDAO dentisteDAO = new DentisteDAO();

    public void ajouterDentiste(Dentiste dentiste) {
        dentisteDAO.save(dentiste);
    }

    public List<Dentiste> obtenirTousLesDentistes() {
        return dentisteDAO.findAll();
    }

    public Dentiste rechercherDentisteParId(int id) {
        return dentisteDAO.findById(id);
    }
}

