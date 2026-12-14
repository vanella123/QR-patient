package service;

import dao.*;
import modele.*;
import db.DatabaseConfig;
import java.sql.Connection;
import java.util.ArrayList;

public class PatientService {

    private final DatabaseConfig dbConfig;

    public PatientService() {
        try {
            dbConfig = new DatabaseConfig("application.properties");
        } catch (java.io.IOException | ClassNotFoundException e) {
            throw new IllegalStateException(
                "Impossible de charger la configuration de la base de données.", e
            );
        }
    }

    // AFFICHER TOUS LES PATIENTS
    public ArrayList<Patient> findAll() throws Exception {
        try (Connection c = dbConfig.openConnection()) {
            return PatientDAO.findAll(c);
        }
    }

    // VERIFIER SI UN PATIENT EXISTE
    public boolean checkExistePatient(Patient p) throws Exception {
        try (Connection c = dbConfig.openConnection()) {
            return PatientDAO.checkExistePatient(c, p);
        }
    }

    // SUPPRIMER UN PATIENT
    public void deletePatient(Patient p) throws Exception {
        try (Connection c = dbConfig.openConnection()) {
            PatientDAO.delete(c, p);
        }
    }

    // ENREGISTRER UN PATIENT
    public void savePatient(Patient p) throws Exception {
        try (Connection c = dbConfig.openConnection()) {
            PatientDAO.save(c, p);
        }
    }

    // MODIFIER UN PATIENT
    public void updatePatient(Patient p) throws Exception {
        try (Connection c = dbConfig.openConnection()) {
            PatientDAO.update(c, p);
        }
    }

    public Patient findById(int d ) throws Exception {
        try(Connection c = dbConfig.openConnection()){
           return PatientDAO.findById(c, d) ; 
        }
    }
}