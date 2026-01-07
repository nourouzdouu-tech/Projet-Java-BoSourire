package ma.Bosourire.dao.implementation;

import ma.Bosourire.dao.api.specificAPI.PersonneDAO;
import ma.Bosourire.dao.exceptions.DaoException;
import ma.Bosourire.model.Personne;

import java.io.*;
import java.util.ArrayList;
import java.util.List;

public class PersonneDAOImpl implements PersonneDAO {
    private static final String FILE_PATH = "personnes.txt";

    @Override
    public void save(Personne personne) throws DaoException {
        try (BufferedWriter writer = new BufferedWriter(new FileWriter(FILE_PATH, true))) {
            writer.write(personne.getId() + "," + personne.getNom() + "," + personne.getPrenom());
            writer.newLine();
        } catch (IOException e) {
            throw new DaoException("Erreur lors de l'enregistrement de la personne : " + e.getMessage());
        }
    }

    @Override
    public Personne findById(int id) throws DaoException {
        try (BufferedReader reader = new BufferedReader(new FileReader(FILE_PATH))) {
            String line;
            while ((line = reader.readLine()) != null) {
                String[] parts = line.split(",");
                if (Integer.parseInt(parts[0]) == id) {
                    return new Personne(Integer.parseInt(parts[0]), parts[1], parts[2]);
                }
            }
        } catch (IOException e) {
            throw new DaoException("Erreur lors de la lecture des données : " + e.getMessage());
        }
        return null;
    }

    @Override
    public List<Personne> findAll() throws DaoException {
        List<Personne> personnes = new ArrayList<>();
        try (BufferedReader reader = new BufferedReader(new FileReader(FILE_PATH))) {
            String line;
            while ((line = reader.readLine()) != null) {
                String[] parts = line.split(",");
                personnes.add(new Personne(Integer.parseInt(parts[0]), parts[1], parts[2]));
            }
        } catch (IOException e) {
            throw new DaoException("Erreur lors de la lecture des personnes : " + e.getMessage());
        }
        return personnes;
    }
}
