package org.example.tpgraph.repository;

import org.example.tpgraph.model.Etudiant;
import org.springframework.data.jpa.repository.JpaRepository;

public interface EtudiantRepo extends JpaRepository<Etudiant, Long> {
}
