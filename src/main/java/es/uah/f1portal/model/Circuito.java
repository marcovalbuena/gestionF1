package es.uah.f1portal.model;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDate;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Entity
@Table(name = "circuitos")
public class Circuito {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private String nombre;

    @Column(nullable = false)
    private String ciudad;

    @Column(nullable = false)
    private String pais;

    private String trazado;

    private Integer numeroVueltas;

    private Integer longitud; // En metros

    private LocalDate fecha;

    // Datos para calculadora ERS
    private Integer curvasLentas;
    private Integer curvasMedias;
    private Integer curvasRapidas;
}