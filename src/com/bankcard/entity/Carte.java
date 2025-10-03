package com.bankcard.entity;

import java.time.LocalDate;

/**
 * Sealed class representing a bank card
 * Only debit, credit, and prepaid cards are permitted
 */
public sealed abstract class Carte 
    permits CarteDebit, CarteCredit, CartePrepayee {
    
    protected Long id;
    protected String numero;
    protected LocalDate dateExpiration;
    protected StatutCarte statut;
    protected Long idClient;

    public Carte(Long id, String numero, LocalDate dateExpiration, StatutCarte statut, Long idClient) {
        this.id = id;
        this.numero = numero;
        this.dateExpiration = dateExpiration;
        this.statut = statut;
        this.idClient = idClient;
    }

    // Getters
    public Long getId() { return id; }
    public String getNumero() { return numero; }
    public LocalDate getDateExpiration() { return dateExpiration; }
    public StatutCarte getStatut() { return statut; }
    public Long getIdClient() { return idClient; }

    // Setters
    public void setId(Long id) { this.id = id; }
    public void setNumero(String numero) { this.numero = numero; }
    public void setDateExpiration(LocalDate dateExpiration) { this.dateExpiration = dateExpiration; }
    public void setStatut(StatutCarte statut) { this.statut = statut; }
    public void setIdClient(Long idClient) { this.idClient = idClient; }

    public abstract String getTypeCarte();
    
    public boolean isExpired() {
        return LocalDate.now().isAfter(dateExpiration);
    }
    
    public boolean isActive() {
        return statut == StatutCarte.ACTIVE && !isExpired();
    }
}