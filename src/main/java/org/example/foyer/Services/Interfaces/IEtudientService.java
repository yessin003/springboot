package org.example.foyer.Services.Interfaces;


import org.example.foyer.entity.Etudient;

import java.util.List;

public interface IEtudientService {
    Etudient ajouterEtudient(Etudient etudient);
    Etudient modifierEtudient(Etudient etudient);
    void supprimerEtudient(Long id);
    Etudient getEtudient(Long id);
    List<Etudient> getEtudients();
}
