package com.apps.archive.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.apps.archive.model.Folder;

public interface FolderRepository extends JpaRepository<Folder,Long>{
    
    
}
