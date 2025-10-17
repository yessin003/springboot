package org.example.foyer.entity;

import jakarta.persistence.*;
import lombok.*;
import lombok.experimental.FieldDefaults;
import org.example.foyer.Repository.ReservationRepository;

@Entity
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@FieldDefaults(level = AccessLevel.PRIVATE)
@Builder
public class Chambre {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    long idChambre;
    long numChambre;
    TypeChambre TypeChambre;
    @OneToMany(cascade = CascadeType.ALL)
    private Set<Reservation> Reservation;
}
