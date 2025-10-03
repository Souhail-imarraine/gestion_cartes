package com.bankcard.entity;

import java.math.BigDecimal;
import java.time.LocalDate;

/**
 * Prepaid card with available balance
 */
public final class CartePrepayee extends Carte {
    private BigDecimal soldeDisponible;

    public CartePrepayee(Long id, String numero, LocalDate dateExpiration, StatutCarte statut, Long idClient, 
                         BigDecimal soldeDisponible) {
        super(id, numero, dateExpiration, statut, idClient);
        this.soldeDisponible = soldeDisponible;
    }

    public BigDecimal getSoldeDisponible() {
        return soldeDisponible;
    }

    public void setSoldeDisponible(BigDecimal soldeDisponible) {
        this.soldeDisponible = soldeDisponible;
    }

    public boolean hasSufficientBalance(BigDecimal amount) {
        return soldeDisponible.compareTo(amount) >= 0;
    }

    public void debitBalance(BigDecimal amount) {
        if (hasSufficientBalance(amount)) {
            this.soldeDisponible = this.soldeDisponible.subtract(amount);
        } else {
            throw new IllegalArgumentException("Solde insuffisant");
        }
    }

    public void creditBalance(BigDecimal amount) {
        this.soldeDisponible = this.soldeDisponible.add(amount);
    }

    @Override
    public String getTypeCarte() {
        return "PREPAYEE";
    }
}