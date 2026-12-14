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

    @UrlMapping(url = "/patient", method = "GET", view = "patient")
    public ModelAndView getPatientById(int id) throws Exception {
        ModelAndView mv = new ModelAndView("patient");
        if (id <= 0) {
            mv.addObject("erreur", "Identifiant patient invalide.");
            return mv;
        }

        Patient patient = patientService.findById(id);
        if (patient == null) {
            mv.addObject("erreur", "Patient introuvable.");
            return mv;
        }

        mv.addObject("patient", patient);
        return mv;
    }
}
