package com.bankcard.entity;

import java.math.BigDecimal;
import java.time.LocalDate;

/**
 * Debit card with daily limit
 */
public final class CarteDebit extends Carte {
    private BigDecimal plafondJournalier;

    public CarteDebit(Long id, String numero, LocalDate dateExpiration, StatutCarte statut, Long idClient, BigDecimal plafondJournalier) {
        super(id, numero, dateExpiration, statut, idClient);
        this.plafondJournalier = plafondJournalier;
    }

    public BigDecimal getPlafondJournalier() {
        return plafondJournalier;
    }

    public void setPlafondJournalier(BigDecimal plafondJournalier) {
        this.plafondJournalier = plafondJournalier;
    }

    @Override
    public String getTypeCarte() {
        return "DEBIT";
    }
}