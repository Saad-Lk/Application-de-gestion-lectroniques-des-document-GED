package com.apps.archive.Service;

import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.apps.archive.model.persone;
import com.apps.archive.model.registreid;
import com.apps.archive.repository.personeRepo;

@Service
public class personneService {
    @Autowired
    personeRepo personeRepo;


    public void addpersoneToregistre(persone p){
     personeRepo.save(p);
    }



     public List<persone> getAllperson(Long id , Long year){
        registreid registreid  = new registreid(id , year);
        return personeRepo.findByRegistreId(registreid);

     }




   
   
}
