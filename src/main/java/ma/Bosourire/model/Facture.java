package ma.Bosourire.model;

public class Facture {
    private Consultation consultation;
    private Patient patient;
    private double montantTotal;

    public Facture(Consultation consultation, Patient patient) {
        this.consultation = consultation;
        this.patient = patient;
        calculerMontant();
    }

    public void calculerMontant() {
        this.montantTotal = consultation.getActes().stream()
                .mapToDouble(Acte::getPrix)
                .sum();
    }

    // Getters et Setters
    public Consultation getConsultation() { return consultation; }
    public void setConsultation(Consultation consultation) {
        this.consultation = consultation;
        calculerMontant();
    }
    public Patient getPatient() { return patient; }
    public void setPatient(Patient patient) { this.patient = patient; }
    public double getMontantTotal() { return montantTotal;}

}
