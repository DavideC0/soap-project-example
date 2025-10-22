package com.example.soap.entity;


import jakarta.persistence.*;

import java.time.LocalDate;

@Entity
@Table(name = "POLIZZA")
public class PolizzaEntity {
    @Id
    @Column(name = "ID_POLIZZA")
    @GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "seq_polizza")
    @SequenceGenerator(name = "seq_polizza", sequenceName = "SEQ_POLIZZA", allocationSize = 1)
    private Integer idPolizza;

    @Column(name = "ID_TIPO_POLIZZA")
    private Integer idTipoPolizza; //identificativo tipo polizza

    @Column(name = "ID_CLASSE")
    private Integer idClasse; //identificativo classe polizza

    @Column(name = "CD_INTESTATARIO")
    private String cdIntestatario; //identificativo intestatario polizza

    @Column(name = "ID_STATO_POLIZZA")
    private Integer idStatoPolizza; //identificativo stato polizza

    @Column(name = "NUM_POLIZZA")
    private String numPolizza;  //numero della polizza

    @Column(name = "DT_INIZIO")
    private LocalDate dtInizio; //data inizio polizza

    @Column(name = "DT_FINE")
    private LocalDate dtFine; //data fine polizza

    @Column(name = "NOTE")
    private String note; //note polizza

    @Column(name = "UTENTE_C")
    private String utenteC;

    @Column(name = "VALIDO")
    private int valido;

    public PolizzaEntity() {
    }

    public PolizzaEntity(Integer idPolizza, Integer idTipoPolizza, Integer idClasse, String cdIntestatario, Integer idStatoPolizza, String numPolizza, LocalDate dtInizio, LocalDate dtFine, String note, String utenteC, int valido) {
        this.idPolizza = idPolizza;
        this.idTipoPolizza = idTipoPolizza;
        this.idClasse = idClasse;
        this.cdIntestatario = cdIntestatario;
        this.idStatoPolizza = idStatoPolizza;
        this.numPolizza = numPolizza;
        this.dtInizio = dtInizio;
        this.dtFine = dtFine;
        this.note = note;
        this.utenteC = utenteC;
        this.valido = valido;
    }

    public Integer getIdPolizza() {
        return idPolizza;
    }

    public void setIdPolizza(Integer idPolizza) {
        this.idPolizza = idPolizza;
    }

    public Integer getIdTipoPolizza() {
        return idTipoPolizza;
    }

    public void setIdTipoPolizza(Integer idTipoPolizza) {
        this.idTipoPolizza = idTipoPolizza;
    }

    public Integer getIdClasse() {
        return idClasse;
    }

    public void setIdClasse(Integer idClasse) {
        this.idClasse = idClasse;
    }

    public String getCdIntestatario() {
        return cdIntestatario;
    }

    public void setCdIntestatario(String cdIntestatario) {
        this.cdIntestatario = cdIntestatario;
    }

    public Integer getIdStatoPolizza() {
        return idStatoPolizza;
    }

    public void setIdStatoPolizza(Integer idStatoPolizza) {
        this.idStatoPolizza = idStatoPolizza;
    }

    public String getNumPolizza() {
        return numPolizza;
    }

    public void setNumPolizza(String numPolizza) {
        this.numPolizza = numPolizza;
    }

    public LocalDate getDtInizio() {
        return dtInizio;
    }

    public void setDtInizio(LocalDate dtInizio) {
        this.dtInizio = dtInizio;
    }

    public LocalDate getDtFine() {
        return dtFine;
    }

    public void setDtFine(LocalDate dtFine) {
        this.dtFine = dtFine;
    }

    public String getNote() {
        return note;
    }

    public void setNote(String note) {
        this.note = note;
    }

    public String getUtenteC() {
        return utenteC;
    }

    public void setUtenteC(String utenteC) {
        this.utenteC = utenteC;
    }

    public int getValido() {
        return valido;
    }

    public void setValido(int valido) {
        this.valido = valido;
    }

    public void setCombinato() {
        this.numPolizza = this.cdIntestatario + "|" + this.idTipoPolizza;
    }
}
