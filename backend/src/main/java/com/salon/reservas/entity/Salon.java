package com.salon.reservas.entity;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.math.BigDecimal;

@Entity
@Getter
@Setter
@NoArgsConstructor
public class Salon {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String nombre;
    private String direccion;
    private String telefono;
    private Integer intervaloHuecosMin;
    private Integer antelacionMinHoras;
    private Integer antelacionMaxDias;
    private Integer maxReservasFuturas;
    private BigDecimal pctSenal;
    private Integer plazoPagoSenalHoras;
    private Integer plazoAnulacionHoras;
    private Integer margenNoShowMin;
    private Integer noShowsSenalMayor;
    private Integer noShowsBloqueo;
    private BigDecimal pctSenalMayor;
}
