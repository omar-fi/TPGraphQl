package org.example.tpgraph;

import org.example.tpgraph.enums.Genre;
import org.example.tpgraph.model.Centre;
import org.example.tpgraph.model.Etudiant;
import org.example.tpgraph.repository.CentreRepo;
import org.example.tpgraph.repository.EtudiantRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class TpGraphApplication  implements CommandLineRunner {

    @Autowired
    EtudiantRepo etudiantRepository;
    @Autowired
    CentreRepo centreRepository;

    public static void main(String[] args) {
        SpringApplication.run(TpGraphApplication.class, args);
    }

    @Override
    public void run(String... args) throws Exception {
        Centre centre1 = Centre.builder()
                .nom("Maarif").adresse("Biranzarane").build();
        centreRepository.save(centre1);
        Centre centre2 = Centre.builder()
                .nom("Oranges").adresse("Oulfa").build();
        centreRepository.save(centre2);
        Etudiant et1 = Etudiant.builder()
                .nom("Adnani").prenom("Brahim").genre(Genre.Homme)
                .centre(centre1).build();
        etudiantRepository.save(et1);

        Etudiant et2 = Etudiant.builder()
                .nom("El Harfi").prenom("Salma").genre(Genre.Femme)
                .centre(centre2).build();
    }
}