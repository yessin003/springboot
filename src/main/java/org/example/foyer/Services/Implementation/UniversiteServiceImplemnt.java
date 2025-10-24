package org.example.foyer.Services.Implementation;

import lombok.AllArgsConstructor;
import lombok.Setter;
import org.example.foyer.Repository.ReservationRepository;
import org.example.foyer.Repository.UniversiteRepository;
import org.example.foyer.Services.Interfaces.IUniversitéService;
import org.example.foyer.entity.Universite;
import org.springframework.stereotype.Service;

import java.util.List;
@AllArgsConstructor
@Service
public class UniversiteServiceImplemnt implements IUniversitéService {

    private final UniversiteRepository universiteRepository;
    private final ReservationRepository reservationRepository;

    @Override
    public Universite ajouterUniversite(Universite universite) {
        return universiteRepository.save(universite);
    }

    @Override
    public Universite modifierUniversite(Universite universite) {
        return universiteRepository.save(universite);
    }

    @Override
    public void supprimerUniversite(Long id) {
        universiteRepository.deleteById(id);

    }

    @Override
    public Universite getUniversite(Long id) {
        return reservationRepository.findBy(id).orElseThrow();
    }

    @Override
    public List<Universite> getUniversites() {
        return reservationRepository.findAll();
    }
}
