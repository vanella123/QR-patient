package service;

import dao.*;
import modele.*;
import db.DatabaseConfig;
import java.sql.Connection;
import java.util.ArrayList;

public class LoginService {

    private final DatabaseConfig dbConfig;

    public LoginService() {
        try {
            dbConfig = new DatabaseConfig("application.properties");
        } catch (java.io.IOException | ClassNotFoundException e) {
            throw new IllegalStateException(
                "Impossible de charger la configuration de la base de données.", e
            );
        }
    }

    // AFFICHER TOUS LES LOGINS
    public ArrayList<Login> findAll() throws Exception {
        try (Connection c = dbConfig.openConnection()) {
            return LoginDAO.findAll(c);
        }
    }

    // RECHERCHER UN LOGIN PAR ID
    public Login findLoginById(int id) throws Exception {
        try (Connection c = dbConfig.openConnection()) {
            return LoginDAO.findLoginById(c, id);
        }
    }

    // ENREGISTRER UN LOGIN
    public void saveLogin(Login l) throws Exception {
        try (Connection c = dbConfig.openConnection()) {
            LoginDAO.save(c, l);
        }
    }

    // MODIFIER UN LOGIN
    public void updateLogin(Login l) throws Exception {
        try (Connection c = dbConfig.openConnection()) {
            LoginDAO.update(c, l);
        }
    }

    // SUPPRIMER UN LOGIN
    public void deleteLogin(Login l) throws Exception {
        try (Connection c = dbConfig.openConnection()) {
            LoginDAO.delete(c, l);
        }
    }

    public void getId(Login l) throws Exception {
        try(Connection c = dbConfig.openConnection()){
            LoginDAO.getId(c , l ) ; 
        }
    }
}