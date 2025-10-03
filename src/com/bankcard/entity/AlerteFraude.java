package com.bankcard.entity;

import java.time.LocalDateTime;

/**
 * Fraud alert record representing a fraud detection alert (immutable)
 * @param id Alert identifier
 * @param description Alert description
 * @param niveau Alert level (INFO, AVERTISSEMENT, CRITIQUE)
 * @param dateCreation Alert creation date
 * @param idCarte Card identifier
 */
public record AlerteFraude(
    Long id,
    String description,
    NiveauAlerte niveau,
    LocalDateTime dateCreation,
    Long idCarte
) {
    public AlerteFraude {
        if (description == null || description.trim().isEmpty()) {
            throw new IllegalArgumentException("La description ne peut pas être vide");
        }
        if (niveau == null) {
            throw new IllegalArgumentException("Le niveau d'alerte ne peut pas être null");
        }
        if (idCarte == null) {
            throw new IllegalArgumentException("L'ID de la carte ne peut pas être null");
        }
        if (dateCreation == null) {
            dateCreation = LocalDateTime.now();
        }
    }
}