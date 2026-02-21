package es.uah.f1portal.model;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Entity
@Table(name = "coches")
public class Coche {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private String nombre;

    @Column(nullable = false, unique = true)
    private String codigo;

    // Valores de recuperación de energía (ERS) en kWh
    private Double ersCurvaLenta;
    private Double ersCurvaMedia;
    private Double ersCurvaRapida;

    private Double consumo; // Litros cada 100km

    @ManyToOne
    @JoinColumn(name = "equipo_id")
    private Equipo equipo;
}