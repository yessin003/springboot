package org.example.foyer.Services.Implementation;

import lombok.AllArgsConstructor;
import org.example.foyer.Repository.BlocRepository;
import org.example.foyer.Services.Interfaces.IBlocService;
import org.example.foyer.entity.Bloc;
import org.springframework.stereotype.Service;

import java.util.List;
@AllArgsConstructor
@Service
public class BlocServiceImplement implements IBlocService {
    private final BlocRepository blocRepository;

    @Override
    public Bloc ajouterBloc(Bloc bloc) {
        return blocRepository.save(bloc);
    }

    @Override
    public Bloc modifierBloc(Bloc bloc) {
        return blocRepository.save(bloc);
    }

    @Override
    public void supprimerBloc(Long id) {
        blocRepository.deleteById(id);

    }

    @Override
    public Bloc getBloc(long id) {
        return blocRepository.findById(id).orElseThrow();
    }

    @Override
    public List<Bloc> getBlocs() {
        return blocRepository.findAll();
    }
}
