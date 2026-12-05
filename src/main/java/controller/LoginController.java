package controller;
import service.* ;
import jakarta.servlet.http.HttpServletRequest;
import annotation.* ;
import entity.* ;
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
    
}