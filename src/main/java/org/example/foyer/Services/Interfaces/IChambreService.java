package org.example.foyer.Services.Interfaces;

import org.example.foyer.entity.Chambre;

import java.util.List;

public interface IChambreService {
    Chambre ajouterChambre(Chambre chambre);
    Chambre modifierChambre(Chambre chambre);
    void supprimerChambre(Long id);
    Chambre getChambre(long id);
    List<Chambre> getChambres();
}
