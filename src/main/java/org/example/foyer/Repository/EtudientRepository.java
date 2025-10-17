package org.example.foyer.Repository;

import org.example.foyer.entity.Etudient;
import org.springframework.data.jpa.repository.JpaRepository;

public interface EtudientRepository extends JpaRepository<Etudient, Long> {
}
