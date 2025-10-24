package org.example.foyer.Services.Interfaces;


import org.example.foyer.entity.Foyer;

import java.util.List;

public interface IFoyerService {
    Foyer ajouterFoyer(Foyer foyer);
    Foyer modifierFoyer(Foyer foyer);
    void supprimerFoyer(Long id);
    Foyer getFoyeer(Long id);
    List<Foyer> getFoyers();


}
