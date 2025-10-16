package org.example.foyer.entity;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import lombok.*;

import java.util.Date;

@Entity
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class Etudient {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private long idEtudient;
    private String nomEt;
    private String prenomEt;
    private String cin;
    private String ecole;
    private Date dateNaissance;
}
