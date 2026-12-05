package modele;

public class Login {

    private int id;
    private String login;
    private String mdp;
    private int idRole;

    public Login() {}

    public Login(int id, String login, String mdp, int idRole) {
        this.id = id;
        this.login = login;
        this.mdp = mdp;
        this.idRole = idRole;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getLogin() {
        return login;
    }

    public void setLogin(String login) {
        this.login = login;
    }

    public String getMdp() {
        return mdp;
    }

    public void setMdp(String mdp) {
        this.mdp = mdp;
    }

    public int getIdRole() {
        return idRole;
    }

    public void setIdRole(int idRole) {
        this.idRole = idRole;
    }
}