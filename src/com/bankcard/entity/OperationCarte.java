package com.bankcard.entity;

import java.math.BigDecimal;
import java.time.LocalDateTime;

/**
 * Operation record representing a card operation (immutable)
 * @param id Operation identifier
 * @param date Operation date and time
 * @param montant Operation amount
 * @param type Operation type (ACHAT, RETRAIT, PAIEMENTENLIGNE)
 * @param lieu Operation location
 * @param idCarte Card identifier
 */
public record OperationCarte(
    Long id,
    LocalDateTime date,
    BigDecimal montant,
    TypeOperation type,
    String lieu,
    Long idCarte
) {
    public OperationCarte {
        if (montant == null || montant.compareTo(BigDecimal.ZERO) <= 0) {
            throw new IllegalArgumentException("Le montant doit être positif");
        }
        if (type == null) {
            throw new IllegalArgumentException("Le type d'opération ne peut pas être null");
        }
        if (lieu == null || lieu.trim().isEmpty()) {
            throw new IllegalArgumentException("Le lieu ne peut pas être vide");
        }
        if (idCarte == null) {
            throw new IllegalArgumentException("L'ID de la carte ne peut pas être null");
        }
    }
}