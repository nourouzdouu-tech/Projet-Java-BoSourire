package ma.Bosourire.model;

import java.util.ArrayList;
import java.util.List;

public class HistoriqueMedicale {
    private List<InterventionMedecin> interventions;
    private String maladies;

    public HistoriqueMedicale() {
        this.interventions = new ArrayList<>();
    }

    public void ajouterIntervention(InterventionMedecin intervention) {
        interventions.add(intervention);
    }

    // Getters et Setters
    public List<InterventionMedecin> getInterventions() { return interventions; }
    public String getMaladies() { return maladies; }
    public void setMaladies(String maladies) { this.maladies = maladies; }

}
