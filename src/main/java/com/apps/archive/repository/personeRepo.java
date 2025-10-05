package com.apps.archive.repository;

import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import com.apps.archive.model.persone;
import com.apps.archive.model.registreid;

public interface personeRepo extends JpaRepository< persone,Long> {
    List<persone> findByRegistreId(registreid id);
    Optional<persone> findByNbordreAndRegistreId(Long nbordre ,registreid id );

    
    
}
