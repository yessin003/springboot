package org.example.foyer.Services.Interfaces;

import org.example.foyer.entity.Reservation;

import java.util.List;

public interface IReservationService {
    Reservation ajouterReservation(Reservation reservation);
    Reservation modifierReservation(Reservation reservation);
    void supprimerReservation(Long id);
    Reservation getReservation(Long id);
    List<Reservation> getReservations();
}
