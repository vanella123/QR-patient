package controller;
import service.* ; 
import jakarta.servlet.http.HttpServletRequest;
import annotation.* ;
import entity.* ; 
import utils.* ;
@Controller
public class PatientController {
    private PatientService patientService ;
    public PatientController() {
        this.patientService = new PatientService();
    }

    @UrlMapping(url = "/patients", method = "GET", view = "patients")
    public ModelAndView afficherPatients(HttpServletRequest request) throws Exception {
        ModelAndView mv = new ModelAndView() ; 
        mv.addObject("patients", patientService.findAll());
        mv.setView("patients");
        return mv;
    }
}
