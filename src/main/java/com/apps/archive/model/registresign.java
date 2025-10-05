package com.apps.archive.model;

import java.util.List;

import javax.persistence.CascadeType;
import javax.persistence.EmbeddedId;
import javax.persistence.Entity;
import javax.persistence.OneToMany;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Data
@AllArgsConstructor
@NoArgsConstructor
public class registresign {
    @EmbeddedId
    private registreid id;
    private String intervalle;

    @OneToMany(mappedBy = "registre", cascade = CascadeType.ALL, orphanRemoval = true)
     private List<personesign> personnes ;    
}
