package com.apps.archive.Service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.apps.archive.model.registreid;
import com.apps.archive.model.registresign;
import com.apps.archive.repository.registresignRepo;

@Service
public class registreSignService {
    @Autowired
    registresignRepo registreRepo;

    //ajouter un registre a la bas de donnée
    public void addregistre(Long id , Long year,String intervalle){
        registreid registreid  = new registreid(id , year);
        registresign reg = new registresign(registreid,intervalle,null);
        registreRepo.save(reg);
    }

     public registresign getRegistre(Long id , Long year){
        registreid registreid  = new registreid(id , year);
         return registreRepo.findById(registreid).get();
     }
    public List<registresign> getAllregistre(){
    return registreRepo.findAll();
    }

   public void deleteregistre(Long id , Long year){
    registreid registreid  =new registreid(id, year);
    registreRepo.deleteById(registreid);
   }
   public void deletAll(){
    registreRepo.deleteAll();
   }
     
   public void updateregistre(Long id , Long year, String inter){
    registresign reg = getRegistre(id, year);
    reg.setIntervalle(inter);
    registreRepo.save(reg);
   }
   public boolean exist(Long id , Long year){
     registreid reg = new registreid(id, year);
     return registreRepo.existsById(reg);
   }
}
