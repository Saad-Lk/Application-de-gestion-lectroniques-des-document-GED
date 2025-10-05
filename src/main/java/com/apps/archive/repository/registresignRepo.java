package com.apps.archive.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.apps.archive.model.registreid;
import com.apps.archive.model.registresign;

public interface registresignRepo extends JpaRepository<registresign,registreid> {
    
}
