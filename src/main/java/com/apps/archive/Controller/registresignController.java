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

import com.apps.archive.Service.personesignService;
import com.apps.archive.Service.registreSignService;
import com.apps.archive.model.personesign;
import com.apps.archive.model.registresign;

@Controller
@RequestMapping("/archive/Registre_DepotSignature")
public class registresignController {
    @Autowired
    personesignService personneService;
    @Autowired
    registreSignService registreService;


    @GetMapping("")
     public String registres(Model model){
            List<registresign> reg;
            reg = registreService.getAllregistre();
            model.addAttribute("registres", reg);
            return "archive/registresign/listeregistre.html";

     }

     @PostMapping("/addregister")
     public String addregistre(@RequestParam("id") Long id  , @RequestParam("year") Long year, HttpSession session){
      if (registreService.exist(id, year)) {
         session.setAttribute("er5", "Registre déja exist");
         return "redirect:";
      } else {
         registreService.addregistre(id, year, null);
         return "redirect:";
      }
       
     }

     @GetMapping("/listepersoneofregistre/{id}/of/{year}")
     public String listepersonneofregistre(@PathVariable("id") Long id , @PathVariable("year") Long year, Model model){
        List<personesign> pers  = personneService.getAllperson(id, year);
        model.addAttribute("personnes", pers);
        model.addAttribute("idregis", id);
        model.addAttribute("year", year);
        return "archive/registresign/listepersoneofregistre.html";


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
        registresign registre  = registreService.getRegistre(idreg, year);
        personesign p =new personesign(id, name, d, nb, objet, ident, adresse, registre);
        personneService.addpersoneToregistre(p);

        return "redirect:/archive/Registre_DepotSignature/listepersoneofregistre/"+idreg+"/of/"+year;
     }
     @GetMapping("/deleteregistre/{id}/{year}")
     public String deleteregistre(@PathVariable("id") Long id , @PathVariable("year") Long year){
        registreService.deleteregistre(id, year);
        return "redirect:/archive/Registre_DepotSignature/";
     }
     @GetMapping("/deleteAll")
     public String deletAll(){
        registreService.deletAll();
        return "redirect:/archive/Registre_DepotSignature/";
     }
       
     @GetMapping("/update/{id}/{year}")
    public String update(@PathVariable("id") Long id , @PathVariable("year") Long year,Model model){
     model.addAttribute("idregistre", id);
     model.addAttribute("annee", year);
        return "archive/registresign/update.html";
    }

    @PostMapping("/update")
    public String updatereg(@RequestParam("id") Long id , @RequestParam("year") Long year , @RequestParam("inter") String inter){
      registreService.updateregistre(id, year, inter);
      return "redirect:";

    }
    
}
