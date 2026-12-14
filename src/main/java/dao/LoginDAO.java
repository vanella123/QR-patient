package dao;

import java.sql.*;
import modele.Login;
import java.util.ArrayList;

public class LoginDAO {

    // LISTE DES LOGINS
    public static ArrayList<Login> findAll(Connection c) throws Exception {
        ArrayList<Login> listeLogin = new ArrayList<>();
        String sql = "SELECT * FROM Login";

        try (PreparedStatement psmt = c.prepareStatement(sql);
             ResultSet rs = psmt.executeQuery()) {

            while (rs.next()) {
                Login l = new Login(
                    rs.getInt("id"),
                    rs.getString("login"),
                    rs.getString("Mdp"),
                    rs.getInt("idRole")
                );

                listeLogin.add(l);
            }
        }

        return listeLogin;
    }

    // RECHERCHER UN LOGIN PAR ID
    public static Login findLoginById(Connection c, int id) throws Exception {
        String sql = "SELECT * FROM Login WHERE id = ?";

        try (PreparedStatement psmt = c.prepareStatement(sql)) {
            psmt.setInt(1, id);

            try (ResultSet rs = psmt.executeQuery()) {
                if (rs.next()) {
                    return new Login(
                        rs.getInt("id"),
                        rs.getString("login"),
                        rs.getString("Mdp"),
                        rs.getInt("idRole")
                    );
                }
            }
        }

        return null;
    }

    // ENREGISTRER UN LOGIN
    public static void save(Connection c, Login l) throws Exception {
        String sql = "INSERT INTO Login (login, Mdp, idRole) VALUES (?, ?, ?)";

        try (PreparedStatement psmt = c.prepareStatement(sql)) {
            psmt.setString(1, l.getLogin());
            psmt.setString(2, l.getMdp());
            psmt.setInt(3, l.getIdRole());

            psmt.executeUpdate();
        }
    }

    // MODIFIER UN LOGIN
    public static void update(Connection c, Login l) throws Exception {
        String sql = "UPDATE Login SET login = ?, Mdp = ?, idRole = ? WHERE id = ?";

        try (PreparedStatement psmt = c.prepareStatement(sql)) {
            psmt.setString(1, l.getLogin());
            psmt.setString(2, l.getMdp());
            psmt.setInt(3, l.getIdRole());
            psmt.setInt(4, l.getId());

            psmt.executeUpdate();
        }
    }

    // SUPPRIMER UN LOGIN
    public static void delete(Connection c, Login l) throws Exception {
        String sql = "DELETE FROM Login WHERE id = ?";

        try (PreparedStatement psmt = c.prepareStatement(sql)) {
            psmt.setInt(1, l.getId());

            psmt.executeUpdate();
        }
    }

    public static void getId(Connection c , Login l) throws Exception {
        String sql = "SELECT * FROM Login where login = ? and Mdp = ? " ; 
        try(PreparedStatement psmt = c.prepareStatement(sql)){
            psmt.setString(1 , l.getLogin()) ; 
            psmt.setString(2 , l.getMdp()) ; 
            try(ResultSet rs = psmt.executeQuery()){
                while(rs.next()){
                    l.setId(rs.getInt("id")) ; 
                }
            }
        }
    }
}
