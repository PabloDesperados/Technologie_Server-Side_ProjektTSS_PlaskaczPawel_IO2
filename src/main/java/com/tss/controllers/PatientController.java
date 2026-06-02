
package com.tss.controllers;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.info.BuildProperties;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import com.tss.repositories.PatientRepository;

import javax.servlet.http.HttpSession;
/**
 *
 * @author pawel
 */
@Controller
@RequestMapping("/")
public class PatientController {
    
    @Autowired
    private PatientRepository patientRepository;
    
    @Autowired(required = false)
    private BuildProperties buildProperties;
    
    @GetMapping
    public String index(Model model, HttpSession session){
        Integer viewsCounter = (Integer) session.getAttribute("viewsCounter");
        if (viewsCounter == null){
            viewsCounter = 0;
        }
        viewsCounter++;
        session.setAttribute("viewsCounter", viewsCounter);
        
        model.addAttribute("patients", patientRepository.findAll());
        model.addAttribute("sessionCounter", viewsCounter);
        
        if (buildProperties != null){
            model.addAttribute("appName", buildProperties.getName());
            model.addAttribute("appVersion", buildProperties.getVersion());
            model.addAttribute("buildTime", buildProperties.getTime().toString());
        } else {
            model.addAttribute("appName", "Klinika Medyczna");
            model.addAttribute("appVersion", "1.0.0-SNAPSHOT");
            model.addAttribute("buildTime", "Bieżąca kompilacja IDE");
        }
        
        return "index.html";
    }
}
