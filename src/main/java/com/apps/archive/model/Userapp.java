package com.apps.archive.model;

import javax.persistence.*;
import lombok.Data;

@Data
@Entity
@Table(name = "User_Table")
public class Userapp {
    @Id
    @GeneratedValue( strategy = GenerationType.IDENTITY)
    private  int id;
    @Column( nullable = false)
    private String nom;
    @Column( nullable = false)
    private  String prenom;
    @Column( nullable = false , unique = true)
    private String email;
    @Column( nullable = false)
    private String password;
    private String role;

}
