package ma.Bosourire.model;
import java.util.Date;
import java.util.List;
import java.util.ArrayList;

public class Consultation {
    private int id;
    private Date date;
    private Dentiste dentiste;
    private Patient patient;
    private List<Acte> actes;

    public Consultation(int id, Date date, Dentiste dentiste, Patient patient) {
        this.id = id;
        this.date = date;
        this.dentiste = dentiste;
        this.patient = patient;
        this.actes = new ArrayList<>();
    }

    public void ajouterActe(Acte acte) {
        actes.add(acte);
    }

    // Getters et Setters
    public int getId() { return id; }
    public void setId(int id) { this.id = id; }
    public Date getDate() { return date; }
    public void setDate(Date date) { this.date = date; }
    public Dentiste getDentiste() { return dentiste; }
    public void setDentiste(Dentiste dentiste) { this.dentiste = dentiste; }
    public Patient getPatient() { return patient; }
    public void setPatient(Patient patient) { this.patient = patient; }
    public List<Acte> getActes() { return actes; }
}
