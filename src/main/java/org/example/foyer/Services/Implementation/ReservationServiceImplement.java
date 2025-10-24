package org.example.foyer.Services.Implementation;

import lombok.AllArgsConstructor;
import org.example.foyer.Repository.BlocRepository;
import org.example.foyer.Repository.ReservationRepository;
import org.example.foyer.Services.Interfaces.IReservationService;
import org.example.foyer.entity.Reservation;
import org.springframework.stereotype.Service;

import java.util.List;
@AllArgsConstructor
@Service
public class ReservationServiceImplement implements IReservationService {
    private final ReservationRepository reservationRepository;
    private final BlocRepository blocRepository;

    @Override
    public Reservation ajouterReservation(Reservation reservation) {
        return reservationRepository.save(reservation);
    }

    @Override
    public Reservation modifierReservation(Reservation reservation) {
        return reservationRepository.save(reservation);
    }

    @Override
    public void supprimerReservation(Long id) {
        reservationRepository.deleteById(id);

    }

    @Override
    public Reservation getReservation(Long id) {
        return reservationRepository.findById(id).orElseThrow();
    }

    @Override
    public List<Reservation> getReservations() {
        return blocRepository.findAll();
    }
}
