package com.apps.archive.Controller;

import java.sql.Date;
import java.util.List;

import javax.servlet.http.HttpSession;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;

import com.apps.archive.Service.personneService;
import com.apps.archive.Service.registreService;
import com.apps.archive.model.persone;
import com.apps.archive.model.registre;

@Controller
@RequestMapping("/archive/Registre_Particulier")
public class registreController {
    @Autowired
    personneService personneService;
    @Autowired
    registreService registreService;


    @GetMapping("")
     public String registres(Model model){
            List<registre> reg;
            reg = registreService.getAllregistre();
            model.addAttribute("registres", reg);
            return "archive/registres/listeregistre.html";

     }

     @PostMapping("/addregister")
     public String addregistre(@RequestParam("id") Long id  , @RequestParam("year") Long year,HttpSession session){
      if (registreService.exist(id, year)) {
         session.setAttribute("er4", "Registre Deja exist");
         return "redirect:"; 
      } else {
         registreService.addregistre(id, year, null);
        return "redirect:";
      }
        
     }

     @GetMapping("/listepersoneofregistre/{id}/of/{year}")
     public String listepersonneofregistre(@PathVariable("id") Long id , @PathVariable("year") Long year, Model model){
        List<persone> pers  = personneService.getAllperson(id, year);
        model.addAttribute("personnes", pers);
        model.addAttribute("idregis", id);
        model.addAttribute("year", year);
        return "archive/registres/listepersoneofregistre.html";


     }
     @PostMapping("/addpersonnetoregistre")
     public String  addpersontoregistre(@RequestParam("id") Long id
     ,@RequestParam("Fullname") String name
     ,@RequestParam("date") Date d 
     ,@RequestParam("nbdoc") int nb
     ,@RequestParam("ident") String ident
     ,@RequestParam("objet") String objet
     ,@RequestParam("adresse") String adresse
     ,@RequestParam("idregs") Long idreg
     ,@RequestParam("année") Long year){
        registre registre  = registreService.getRegistre(idreg, year);
        persone p =new persone(id, name, d, nb, objet, ident, adresse, registre);
        personneService.addpersoneToregistre(p);

        return "redirect:/archive/Registre_Particulier/listepersoneofregistre/"+idreg+"/of/"+year;
     }
     @GetMapping("/deleteregistre/{id}/{year}")
     public String deleteregistre(@PathVariable("id") Long id , @PathVariable("year") Long year){
        registreService.deleteregistre(id, year);
        return "redirect:/archive/Registre_Particulier/";
     }
     @GetMapping("/deleteAll")
     public String deletAll(){
        registreService.deletAll();
        return "redirect:/archive/Registre_Particulier/";
     }
       
     @GetMapping("/update/{id}/{year}")
    public String update(@PathVariable("id") Long id , @PathVariable("year") Long year,Model model){
     model.addAttribute("idregistre", id);
     model.addAttribute("annee", year);
        return "archive/registres/update.html";
    }

    @PostMapping("/update")
    public String updatereg(@RequestParam("id") Long id , @RequestParam("year") Long year , @RequestParam("inter") String inter){
      registreService.updateregistre(id, year, inter);
      return "redirect:";

    }
}
