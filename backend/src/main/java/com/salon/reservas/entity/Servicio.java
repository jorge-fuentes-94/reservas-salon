package com.salon.reservas.entity;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;

import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.*;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity 
@Getter
@Setter
@NoArgsConstructor
@Table(name = "servicio")
public class Servicio {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String categoria;
    private String nombre;
    private BigDecimal precio;
    private Boolean activo = true;

    @JsonIgnore
    @OneToMany(mappedBy = "servicio")
    private List<TramoServicio> tramos = new ArrayList<>();


}
