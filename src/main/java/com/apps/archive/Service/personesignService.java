package com.apps.archive.Service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.apps.archive.model.personesign;
import com.apps.archive.model.registreid;
import com.apps.archive.repository.personesignRepo;

@Service
public class personesignService {
    @Autowired
    personesignRepo personeRepo;


    public void addpersoneToregistre(personesign p){
     personeRepo.save(p);
    }



     public List<personesign> getAllperson(Long id , Long year){
        registreid registreid  = new registreid(id , year);
        return personeRepo.findByRegistreId(registreid);

     }


}
