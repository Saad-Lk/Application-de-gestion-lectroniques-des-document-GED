package com.apps.archive.model;

import java.sql.Date;

import javax.persistence.Entity;
import javax.persistence.FetchType;
import javax.persistence.Id;
import javax.persistence.IdClass;
import javax.persistence.JoinColumn;
import javax.persistence.ManyToOne;
import javax.persistence.Table;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Table(name = "Personne_registre_particulier")
@Data
@AllArgsConstructor
@NoArgsConstructor
@IdClass(registretionid.class)
public class persone {
    @Id
    private Long nbordre;
    private String fullname;
    private Date dategalisation;
    private int nbdoc;
    private String objet;
    private String identite;
    private String adresse;


    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "id" )
    @JoinColumn(name = "year")
     private registre registre;

    
}
