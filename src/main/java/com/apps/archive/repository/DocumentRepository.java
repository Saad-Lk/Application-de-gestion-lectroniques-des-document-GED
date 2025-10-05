package com.apps.archive.repository;


import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.apps.archive.model.document;
@Repository
public interface DocumentRepository extends JpaRepository<document,Long> {
     document findByName(String Name);
     List<document> findByFolderIsNull();
     List<document> findByFolderIdfolder(Long id);
     void deleteByFolderIsNull();
    
   

    
}
