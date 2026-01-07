package ma.Bosourire.dao;
import ma.Bosourire.model.Dentiste;

import java.util.ArrayList;
import java.util.List;

public class DentisteDAO implements GenericDAO<Dentiste> {
    private List<Dentiste> dentistes = new ArrayList<>();

    @Override
    public void save(Dentiste dentiste) {
        dentistes.add(dentiste);
    }

    @Override
    public void update(Dentiste dentiste) {
        for (int i = 0; i < dentistes.size(); i++) {
            if (dentistes.get(i).getId() == dentiste.getId()) {
                dentistes.set(i, dentiste);
            }
        }
    }

    @Override
    public void delete(int id) {
        dentistes.removeIf(d -> d.getId() == id);
    }

    @Override
    public Dentiste findById(int id) {
        return dentistes.stream().filter(d -> d.getId() == id).findFirst().orElse(null);
    }

    @Override
    public List<Dentiste> findAll() {
        return dentistes;
    }
}

