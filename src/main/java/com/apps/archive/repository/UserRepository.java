package com.apps.archive.repository;

import com.apps.archive.model.Userapp;

import org.springframework.transaction.annotation.Transactional;
import org.springframework.data.repository.CrudRepository;
import org.springframework.stereotype.Repository;
@Repository
@Transactional(readOnly=true)
public interface UserRepository extends CrudRepository<Userapp , Integer> {
    public  boolean existsByEmail(String email);
    public Userapp findByEmail(String email);
    //Optional<User> findByEmail(String email);
    

}
