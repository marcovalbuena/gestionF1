package es.uah.f1portal.model;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.ToString;

import java.util.ArrayList;
import java.util.List;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Entity
@Table(name = "equipos")
public class Equipo {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private String nombre;

    private String logo;

    private String twitter;

    // Relación inversa: Un equipo tiene varios pilotos
    // mappedBy = "equipo" hace referencia al campo 'equipo' en la clase Piloto
    @OneToMany(mappedBy = "equipo", cascade = CascadeType.ALL, orphanRemoval = true)
    @ToString.Exclude
    private List<Piloto> pilotos = new ArrayList<>();

    // Relación inversa: Un equipo tiene varios coches
    @OneToMany(mappedBy = "equipo", cascade = CascadeType.ALL, orphanRemoval = true)
    @ToString.Exclude
    private List<Coche> coches = new ArrayList<>();

    // Relación inversa: Un equipo tiene varios responsables (Usuarios)
    @OneToMany(mappedBy = "equipo")
    @ToString.Exclude
    private List<Usuario> responsables = new ArrayList<>();
}