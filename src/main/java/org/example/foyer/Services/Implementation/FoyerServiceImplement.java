package org.example.foyer.Services.Implementation;

import lombok.AllArgsConstructor;
import org.example.foyer.Repository.BlocRepository;
import org.example.foyer.Repository.FoyerRepository;
import org.example.foyer.Services.Interfaces.IFoyerService;
import org.example.foyer.entity.Foyer;
import org.springframework.stereotype.Service;

import java.util.List;
@AllArgsConstructor
@Service
public class FoyerServiceImplement implements IFoyerService {
    private final FoyerRepository foyerRepository;
    private final BlocRepository blocRepository;

    @Override
    public Foyer ajouterFoyer(Foyer foyer) {
        return foyerRepository.save(foyer);
    }

    @Override
    public Foyer modifierFoyer(Foyer foyer) {
        return foyerRepository.save(foyer);
    }

    @Override
    public void supprimerFoyer(Long id) {
        foyerRepository.deleteById(id);

    }

    @Override
    public Foyer getFoyeer(Long id) {
        return foyerRepository.findById(id).orElseThrow();
    }

    @Override
    public List<Foyer> getFoyers() {
        return blocRepository.findAll();
    }
}
