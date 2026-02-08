package com.example.campingrental.entity;

import jakarta.persistence.*;
import java.time.LocalDate;

@Entity
public class Rezerwacja {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(optional = false)
    private Klient klient;

    @ManyToOne(optional = false)
    private Sprzet sprzet;

    private LocalDate dataOd;
    private LocalDate dataDo;

    @Enumerated(EnumType.STRING)
    private StatusRezerwacji status = StatusRezerwacji.NOWA;

    public Rezerwacja() {}

    public Long getId() { return id; }
    public Klient getKlient() { return klient; }
    public void setKlient(Klient klient) { this.klient = klient; }
    public Sprzet getSprzet() { return sprzet; }
    public void setSprzet(Sprzet sprzet) { this.sprzet = sprzet; }
    public LocalDate getDataOd() { return dataOd; }
    public void setDataOd(LocalDate dataOd) { this.dataOd = dataOd; }
    public LocalDate getDataDo() { return dataDo; }
    public void setDataDo(LocalDate dataDo) { this.dataDo = dataDo; }
    public StatusRezerwacji getStatus() { return status; }
    public void setStatus(StatusRezerwacji status) { this.status = status; }
}