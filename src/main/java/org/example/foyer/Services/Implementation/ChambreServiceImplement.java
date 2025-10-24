package org.example.foyer.Services.Implementation;

import lombok.AllArgsConstructor;
import org.example.foyer.Repository.BlocRepository;
import org.example.foyer.Repository.ChambreRepository;
import org.example.foyer.Services.Interfaces.IChambreService;
import org.example.foyer.entity.Chambre;
import org.springframework.stereotype.Repository;
import org.springframework.stereotype.Service;

import java.util.List;
@AllArgsConstructor
@Service

public class ChambreServiceImplement implements IChambreService {
    private final ChambreRepository chambreRepository;
    private final BlocRepository blocRepository;

    @Override
    public Chambre ajouterChambre(Chambre chambre) {
        return chambreRepository.save(chambre);
    }

    @Override
    public Chambre modifierChambre(Chambre chambre) {
        return chambreRepository.save(chambre);
    }

    @Override
    public void supprimerChambre(Long id) {
        chambreRepository.deleteById(id);


    }

    @Override
    public Chambre getChambre(long id) {
        return blocRepository.findById(id).orElseThrow();
    }

    @Override
    public List<Chambre> getChambres() {
        return blocRepository.findAll();
    }
}
