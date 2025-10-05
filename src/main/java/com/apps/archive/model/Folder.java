package com.apps.archive.model;

import java.util.ArrayList;
import java.util.List;

import javax.persistence.CascadeType;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.OneToMany;
import javax.persistence.Table;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
@Entity
@Table(name = "folder_table")
@AllArgsConstructor
@NoArgsConstructor
@Data
public class Folder {
@Id
    private Long idfolder;
     private String Name;

     @OneToMany(mappedBy = "folder", cascade = CascadeType.ALL, orphanRemoval = true)
     List<document> documents = new ArrayList<>();
    
}
