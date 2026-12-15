package controller;
import service.* ; 
import jakarta.servlet.http.HttpServletRequest;
import annotation.* ;
import entity.* ; 
import utils.* ;

import modele.*;
@Controller
public class PatientController {
    private PatientService patientService ;
    public PatientController() {
        this.patientService = new PatientService();
    }
    @Auth
    @UrlMapping(url = "/patients", method = "GET", view = "patients")
    public ModelAndView afficherPatients(HttpServletRequest request) throws Exception {
        ModelAndView mv = new ModelAndView() ; 
        mv.addObject("patients", patientService.findAll());
        mv.setView("patients");
        return mv;
    }
    
    @ApiRest
    @UrlMapping(url = "/patient", method = "GET")
    public Patient getPatientById(int id) throws Exception {
        return patientService.findById(id);
    }

    @Auth
    @UrlMapping(url ="detailPatient", method = "GET", view = "detailPatient")
    public Patient getDetailPatient(int id) throws Exception{
        return patientService.findById(id);
    }
}

