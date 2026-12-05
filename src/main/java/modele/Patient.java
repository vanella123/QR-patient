package modele ; 

public class Patient {
    private int id ; 
    public int getId(){
        return  id ; 
    }
    public void setId(int id ){
        this.id = id ; 
    }
    
    private String etat_civile ; 
    public String getEtat_civile(){
        return  etat_civile ; 
    }
    public void setEtat_civile(String etat_civile){
        this.etat_civile = etat_civile ; 
    }

    public Patient (int id , String etat_civile){
        this.id = id ; 
        this.etat_civile = etat_civile ;
    }

    public Patient (){}
}