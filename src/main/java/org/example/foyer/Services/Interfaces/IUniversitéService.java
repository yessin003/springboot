package org.example.foyer.Services.Interfaces;

import org.example.foyer.entity.Universite;

import java.util.List;

public interface IUniversitéService {
    Universite ajouterUniversite(Universite universite);
    Universite modifierUniversite(Universite universite);
    void supprimerUniversite(Long id);
    Universite getUniversite(Long id);
    List<Universite> getUniversites();
}
