package org.example.tpgraph.dto;

import org.example.tpgraph.enums.Genre;

public record EtudiantDTO (
        String nom,
        String prenom,
        Genre genre,
        Long centreId
) {
}