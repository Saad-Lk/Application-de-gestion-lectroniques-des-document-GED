package com.apps.archive.model;

import java.io.Serializable;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
@Data
@AllArgsConstructor
@NoArgsConstructor
public class registretionid implements Serializable {
    private Long nbordre;
    private registreid registre;
}
