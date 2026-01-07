package ma.Bosourire.model;
import java.util.Date;
import java.util.List;
import java.util.ArrayList;

// Classe Utilisateur
public abstract class Utilisateur extends Personne {
    protected String username;
    protected String password;

    public Utilisateur(int id, String nom, String prenom, String username, String password) {
        super(id, nom, prenom);
        this.username = username;
        this.password = password;
    }

    public boolean login(String username, String password) {
        return this.username.equals(username) && this.password.equals(password);
    }

    public void logout() {
        // Implémentation de la déconnexion
    }

    // Getters et Setters
    public String getUsername() { return username; }
    public void setUsername(String username) { this.username = username; }
    public String getPassword() { return password; }
    public void setPassword(String password) { this.password = password; }
}

