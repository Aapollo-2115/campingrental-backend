package com.example.campingrental.entity;

import jakarta.persistence.*;

@Entity
public class Sprzet {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String nazwa;
    private String typ;
    private double cenaZaDobe;

    @Enumerated(EnumType.STRING)
    private StatusSprzetu status = StatusSprzetu.DOSTEPNY;

    public Sprzet() {}

    public Long getId() { return id; }
    public String getNazwa() { return nazwa; }
    public void setNazwa(String nazwa) { this.nazwa = nazwa; }
    public String getTyp() { return typ; }
    public void setTyp(String typ) { this.typ = typ; }
    public double getCenaZaDobe() { return cenaZaDobe; }
    public void setCenaZaDobe(double cenaZaDobe) { this.cenaZaDobe = cenaZaDobe; }
    public StatusSprzetu getStatus() { return status; }
    public void setStatus(StatusSprzetu status) { this.status = status; }
}