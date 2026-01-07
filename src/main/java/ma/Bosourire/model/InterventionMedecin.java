package ma.Bosourire.model;

import java.util.Date;

public class InterventionMedecin {
    private int id;
    private Date date;
    private String description;

    public InterventionMedecin(int id, Date date, String description) {
        this.id = id;
        this.date = date;
        this.description = description;
    }

    // Getters et Setters
    public int getId() { return id; }
    public void setId(int id) { this.id = id; }
    public Date getDate() { return date; }
    public void setDate(Date date) { this.date = date; }
    public String getDescription() { return description; }
    public void setDescription(String description) { this.description = description; }
}
