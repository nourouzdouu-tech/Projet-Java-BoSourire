package ma.Bosourire.model;
import java.util.Date;
import java.util.List;
import java.util.ArrayList;

public class Patient extends Personne {
    private Date dateNaissance;
    private DossierMedicale dossierMedical;

    public Patient(int id, String nom, String prenom, Date dateNaissance) {
        super(id, nom, prenom);
        this.dateNaissance = dateNaissance;
        this.dossierMedical = new DossierMedicale();
    }

    // Getters et Setters
    public Date getDateNaissance() { return dateNaissance; }
    public void setDateNaissance(Date dateNaissance) { this.dateNaissance = dateNaissance; }
    public DossierMedicale getDossierMedical() { return dossierMedical; }
    public void setDossierMedical(DossierMedicale dossierMedical) { this.dossierMedical = dossierMedical; }
}
