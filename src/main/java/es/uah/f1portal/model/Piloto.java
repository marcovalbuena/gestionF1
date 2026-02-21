package es.uah.f1portal.model;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Entity
@Table(name = "pilotos")
public class Piloto {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private String nombre;

    @Column(nullable = false)
    private String apellidos;

    @Column(nullable = false, unique = true, length = 3)
    private String siglas; // Máximo 3 letras, único (ej: HAM)

    @Column(nullable = false, unique = true)
    private Integer dorsal; // Único

    private String imagen; // URL o nombre de archivo

    private String pais;

    private String twitter;

    @ManyToOne
    @JoinColumn(name = "equipo_id")
    private Equipo equipo;
}