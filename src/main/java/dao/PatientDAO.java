package dao;
import modele.* ; 
import java.util.* ; 
import java.sql.* ; 
public class PatientDAO {
    public PatientDAO(){}
    public static ArrayList<Patient> getAll(Connection c) throws Exception{
        String sql = "SELECT * FROM patient" ; 
        ArrayList<Patient> listePatients = new ArrayList<>() ; 
        try(PreparedStatement psmt = c.prepareStatement(sql)){
            ResultSet rs = psmt.executeQuery() ; 
            while(rs.next()){
                Patient p = new Patient() ; 
                p.setId(rs.getInt("id")) ; 
                p.setEtat_civile(rs.getString("etat_civile")) ; 
                listePatients.add(p) ; 
            }
            return listePatients ;
        } catch (Exception e ){
            throw e ; 
        }
    }
    public static boolean chechExistePatient(Connection c , Patient p) throws Exception {
        String sql = "SELECT * FROM patient where id = ? " ; 
        try(PreparedStatement psmt = c.prepareStatement(sql)){
            psmt.setInt(1, p.getId());
            try(ResultSet rs = psmt.executeQuery()){
                if(rs.next()){
                    return true ; 
                }
                return  false ; 
            }
        } catch (Exception e ){
            throw e ; 
        }
    }

    public static void delete(Connection c , Patient p ) throws Exception{
        String sql = "DELETE FROM patient where id = ? " ; 
        try(PreparedStatement psmt = c.prepareStatement(sql)){
            psmt.setInt(1 , p.getId()) ; 
            int rowsAffected = psmt.executeUpdate() ; 
            if(rowsAffected == 0 ) {
                throw new Exception("Aucun patient trouvé avec l'ID spécifié : " + p.getId());
            }
            System.out.println("Patient supprimé avec succès. Nombre de lignes affectées : " + rowsAffected);
        }
    }

    public static void save(Connection c , Patient p) throws Exception{
        String sql = "INSERT INTO patient (etat_civile) VALUES (?)" ; 
        try(PreparedStatement psmt = c.prepareStatement(sql)){
            psmt.setString(1 , p.getEtat_civile()) ; 
            int rowsAffected = psmt.executeUpdate() ; 
            if(rowsAffected == 0 ) {
                throw new Exception("Erreur lors de l'insertion du patient.");
            }
            System.out.println("Patient inséré avec succès. Nombre de lignes affectées : " + rowsAffected);
        }
    }

    public static void update(Connection c , Patient p) throws Exception{
        String sql = "UPDATE patient SET etat_civile = ? WHERE id = ?" ; 
        try(PreparedStatement psmt = c.prepareStatement(sql)){
            psmt.setString(1 , p.getEtat_civile()) ; 
            psmt.setInt(2 , p.getId()) ; 
            int rowsAffected = psmt.executeUpdate() ; 
            if(rowsAffected == 0 ) {
                throw new Exception("Aucun patient trouvé avec l'ID spécifié : " + p.getId());
            }
            System.out.println("Patient mis à jour avec succès. Nombre de lignes affectées : " + rowsAffected);
        }
    }
}
