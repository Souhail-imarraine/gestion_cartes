package com.bankcard.entity;

import java.math.BigDecimal;
import java.time.LocalDate;

/**
 * Credit card with monthly limit and interest rate
 */
public final class CarteCredit extends Carte {
    private BigDecimal plafondMensuel;
    private BigDecimal tauxInteret;

    public CarteCredit(Long id, String numero, LocalDate dateExpiration, StatutCarte statut, Long idClient, 
                       BigDecimal plafondMensuel, BigDecimal tauxInteret) {
        super(id, numero, dateExpiration, statut, idClient);
        this.plafondMensuel = plafondMensuel;
        this.tauxInteret = tauxInteret;
    }

    public BigDecimal getPlafondMensuel() {
        return plafondMensuel;
    }

    public void setPlafondMensuel(BigDecimal plafondMensuel) {
        this.plafondMensuel = plafondMensuel;
    }

    public BigDecimal getTauxInteret() {
        return tauxInteret;
    }

    public void setTauxInteret(BigDecimal tauxInteret) {
        this.tauxInteret = tauxInteret;
    }

    @Override
    public String getTypeCarte() {
        return "CREDIT";
    }
}