package org.example.foyer.Services.Implementation;

import lombok.AllArgsConstructor;
import org.example.foyer.Repository.BlocRepository;
import org.example.foyer.Repository.EtudientRepository;
import org.example.foyer.Services.Interfaces.IEtudientService;
import org.example.foyer.entity.Etudient;
import org.springframework.stereotype.Service;

import java.util.List;
@AllArgsConstructor
@Service
public class EtudientServiceImplement implements IEtudientService {
    private final EtudientRepository etudientRepository;
    private final BlocRepository blocRepository;

    @Override
    public Etudient ajouterEtudient(Etudient etudient) {
        return etudientRepository.save(etudient);
    }

    @Override
    public Etudient modifierEtudient(Etudient etudient) {
        return etudientRepository.save(etudient);
    }

    @Override
    public void supprimerEtudient(Long id) {
        etudientRepository.deleteById(id);


    }

    @Override
    public Etudient getEtudient(Long id) {
        return blocRepository.findById(id).orElseThrow();
    }

    @Override
    public List<Etudient> getEtudients() {
        return blocRepository.findAll();
    }
}
