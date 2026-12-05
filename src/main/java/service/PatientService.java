package service;
import dao.* ; 
import modele.* ;
import db.DatabaseConfig;
import java.sql.Connection;
import java.util.ArrayList;

public class PatientService {
    private final DatabaseConfig dbConfig;

    public PatientService() {
        try {
            dbConfig = new DatabaseConfig("application.properties");
        } catch (java.io.IOException | ClassNotFoundException e) {
            throw new IllegalStateException("Impossible de charger la configuration de la base de données.", e);
        }
    }

    public ArrayList<Patient> findAll() throws Exception {
        try(Connection c = dbConfig.openConnection()){
            return PatientDAO.getAll(c) ; 
        } catch(Exception e){
            throw e ; 
        }
    }

    public boolean checkExistePatient(Patient p) throws Exception {
        try(Connection c = dbConfig.openConnection()){
            return PatientDAO.chechExistePatient(c , p) ; 
        } catch(Exception e){
            throw e ; 
        }
    }

    public void deletePatient(Patient p) throws Exception {
        try(Connection c = dbConfig.openConnection()){
            PatientDAO.delete(c , p) ; 
        } catch(Exception e){
            throw e ; 
        }
    }

    public void savePatient(Patient p) throws Exception {
        try(Connection c = dbConfig.openConnection()){
            PatientDAO.save(c , p) ; 
        } catch(Exception e){
            throw e ; 
        }
    }
    
    public void updatePatient(Patient p) throws Exception {
        try(Connection c = dbConfig.openConnection()){
            PatientDAO.update(c , p) ; 
        } catch(Exception e){
            throw e ; 
        }
    }
}
