package com.apps.archive.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.apps.archive.model.registre;
import com.apps.archive.model.registreid;

public interface registreRepo extends JpaRepository<registre , registreid> {
    
}
