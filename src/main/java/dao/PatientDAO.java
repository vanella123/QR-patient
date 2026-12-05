package dao;

import java.sql.*;
import java.util.ArrayList;
import modele.Patient;

public class PatientDAO {

    public static ArrayList<Patient> findAll(Connection c) throws Exception {
        ArrayList<Patient> patients = new ArrayList<>();

        String sql = "SELECT * FROM patient";

        try (PreparedStatement ps = c.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {
                Patient p = new Patient(
                    rs.getInt("id"),
                    rs.getString("nom"),
                    rs.getString("prenom"),
                    rs.getString("date_naissance"),
                    rs.getString("sexe"),
                    rs.getString("adresse"),
                    rs.getString("telephone"),
                    rs.getString("email"),
                    rs.getString("profession")
                );

                patients.add(p);
            }
        }

        return patients;
    }

    // RECHERCHER UN PATIENT PAR ID
    public static Patient findById(Connection c, int id) throws Exception {
        String sql = "SELECT * FROM patient WHERE id = ?";

        try (PreparedStatement ps = c.prepareStatement(sql)) {
            ps.setInt(1, id);

            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    return new Patient(
                        rs.getInt("id"),
                        rs.getString("nom"),
                        rs.getString("prenom"),
                        rs.getString("date_naissance"),
                        rs.getString("sexe"),
                        rs.getString("adresse"),
                        rs.getString("telephone"),
                        rs.getString("email"),
                        rs.getString("profession")
                    );
                }
            }
        }

        return null;
    }

    // VERIFIER SI UN PATIENT EXISTE
    public static boolean checkExistePatient(Connection c, Patient p) throws Exception {
        String sql = "SELECT COUNT(*) FROM patient WHERE id = ?";

        try (PreparedStatement ps = c.prepareStatement(sql)) {
            ps.setInt(1, p.getId());

            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    return rs.getInt(1) > 0;
                }
            }
        }

        return false;
    }

    // SUPPRIMER UN PATIENT
    public static void delete(Connection c, Patient p) throws Exception {
        String sql = "DELETE FROM patient WHERE id = ?";

        try (PreparedStatement ps = c.prepareStatement(sql)) {
            ps.setInt(1, p.getId());
            ps.executeUpdate();
        }
    }

    // ENREGISTRER UN PATIENT
    public static void save(Connection c, Patient p) throws Exception {
        String sql = "INSERT INTO patient (nom, prenom, date_naissance, sexe, adresse, telephone, email, profession) "
                   + "VALUES (?, ?, ?, ?, ?, ?, ?, ?)";

        try (PreparedStatement ps = c.prepareStatement(sql)) {
            ps.setString(1, p.getNom());
            ps.setString(2, p.getPrenom());
            ps.setString(3, p.getDate_naissance());
            ps.setString(4, p.getSexe());
            ps.setString(5, p.getAdresse());
            ps.setString(6, p.getTelephone());
            ps.setString(7, p.getEmail());
            ps.setString(8, p.getProfession());

            ps.executeUpdate();
        }
    }

    // MODIFIER UN PATIENT
    public static void update(Connection c, Patient p) throws Exception {
        String sql = "UPDATE patient SET nom = ?, prenom = ?, date_naissance = ?, "
                   + "sexe = ?, adresse = ?, telephone = ?, email = ?, profession = ? "
                   + "WHERE id = ?";

        try (PreparedStatement ps = c.prepareStatement(sql)) {
            ps.setString(1, p.getNom());
            ps.setString(2, p.getPrenom());
            ps.setString(3, p.getDate_naissance());
            ps.setString(4, p.getSexe());
            ps.setString(5, p.getAdresse());
            ps.setString(6, p.getTelephone());
            ps.setString(7, p.getEmail());
            ps.setString(8, p.getProfession());
            ps.setInt(9, p.getId());

            ps.executeUpdate();
        }
    }
}