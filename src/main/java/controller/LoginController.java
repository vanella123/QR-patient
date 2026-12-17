package controller;
import service.* ;
import jakarta.servlet.http.HttpServletRequest;
import annotation.* ;
import entity.* ;
import modele.* ; 
import java.util.ArrayList ;
@Controller
public class LoginController {
    private LoginService loginService ;
    public LoginController() {
        this.loginService = new LoginService();
    }
    @UrlMapping (url = "/afficherFormulaire" , method = "GET", view = "login")
    public ModelAndView afficherLogin() throws Exception {
        ModelAndView mv = new ModelAndView() ;
        mv.setView("login");
        return mv;
    }

    @UrlMapping(url = "/login", method = "POST")
    public Object login(Login login, MySession session) throws Exception {
        loginService.getId(login);

        if (login.getId() == 0) {
            ModelAndView mv = new ModelAndView("login");
            mv.addObject("erreur", "Login ou mot de passe incorrect");
            return mv;
        }

        
        

        session.setAttribute("userConnecte", login.getLogin());
        return "redirect:/patients";
    }

    @UrlMapping (url = "/logout" , method = "GET")
    public String logout(MySession session) {
        session.removeAttribute("userConnecte");
        return "redirect:/login" ; 
    }

}
