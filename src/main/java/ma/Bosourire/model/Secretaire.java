package ma.Bosourire.model;
//Classe Secretaire
public class Secretaire extends Utilisateur {
    private String role;

    public Secretaire(int id, String nom, String prenom, String username, String password, String role) {
        super(id, nom, prenom, username, password);
        this.role = role;
    }

    // Getters et Setters
    public String getRole() { return role; }
    public void setRole(String role) { this.role = role; }
}
