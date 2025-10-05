package com.apps.archive.model;

import java.sql.Date;

import javax.persistence.Entity;
import javax.persistence.FetchType;
import javax.persistence.Id;
import javax.persistence.Lob;
import javax.persistence.ManyToOne;
import javax.persistence.Table;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Table(name = "Document_table")
@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class document {
@Id
    private Long iddoc;
    private String type;
    private String description;
    private String name;
    private Date Date;
    @Lob
    private byte[] Documentdata;
    
    @ManyToOne(fetch = FetchType.LAZY)
    private Folder folder ;


    
}
