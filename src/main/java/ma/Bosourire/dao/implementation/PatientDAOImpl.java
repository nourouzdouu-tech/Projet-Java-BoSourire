package ma.Bosourire.dao.implementation;

import ma.Bosourire.dao.api.specificAPI.PersonneDAO;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.Date;


public class PatientDAOImpl {
    private Connection connection;
    private int id;
    private Date dateNaissance;
    private String dossierMedical;

    public PatientDAOImpl(Connection connection) {
        this.connection = connection;
    }

    @Override
    public Date getDateNaissance() {
        return dateNaissance;
    }

    @Override
    public String getDossierMedical() {
        return dossierMedical;
    }

    @Override
    public void save() {
        String sql = "INSERT INTO patient (date_naissance, dossier_medical) VALUES (?, ?)";
        try (PreparedStatement pstmt = connection.prepareStatement(sql)) {
            pstmt.setDate(1, new java.sql.Date(dateNaissance.getTime()));
            pstmt.setString(2, dossierMedical);
            pstmt.executeUpdate();
        } catch (SQLException e) {
            e.printStackTrace();
}
    }

}
