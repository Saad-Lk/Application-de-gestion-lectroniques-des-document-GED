package com.apps.archive.repository;

import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import com.apps.archive.model.personesign;
import com.apps.archive.model.registreid;

public interface personesignRepo extends JpaRepository<personesign,Long> {
    List<personesign> findByRegistreId(registreid id);
    Optional<personesign> findByNbordreAndRegistreId(Long nbordre ,registreid id );
}
