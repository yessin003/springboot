package org.example.foyer.entity;

import jakarta.persistence.*;
import lombok.*;
import lombok.experimental.FieldDefaults;

import java.util.Date;
import java.util.Set;

@Entity
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@FieldDefaults(level = AccessLevel.PRIVATE)
@Builder
public class Etudient {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    long idEtudient;
    String nomEt;
    String prenomEt;
    String cin;
    String ecole;
    Date dateNaissance;
    @ManyToMany(mappedBy="Etudient", cascade = CascadeType.ALL)
    private Set<Reservation> equipes;
}
