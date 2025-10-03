package com.bankcard.entity;

/**
 * Client record representing a bank client
 * @param id Client identifier
 * @param nom Client name
 * @param email Client email
 * @param telephone Client phone number
 */
public record Client(
    Long id,
    String nom,
    String email,
    String telephone
) {
    public Client {
        if (nom == null || nom.trim().isEmpty()) {
            throw new IllegalArgumentException("Le nom ne peut pas être vide");
        }
        if (email == null || !email.contains("@")) {
            throw new IllegalArgumentException("Email invalide");
        }
        if (telephone == null || telephone.trim().isEmpty()) {
            throw new IllegalArgumentException("Le téléphone ne peut pas être vide");
        }
    }
}