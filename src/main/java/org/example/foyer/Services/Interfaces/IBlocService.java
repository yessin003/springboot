package org.example.foyer.Services.Interfaces;

import org.example.foyer.entity.Bloc;

import java.util.List;

public interface IBlocService {
    Bloc ajouterBloc(Bloc bloc);
    Bloc modifierBloc(Bloc bloc);
    void supprimerBloc(Long id);
    Bloc getBloc(long id);
    List<Bloc> getBlocs();

}
