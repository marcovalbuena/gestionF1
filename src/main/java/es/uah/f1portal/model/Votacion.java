package es.uah.f1portal.model;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.ToString;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Entity
@Table(name = "votaciones")
public class Votacion {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false, unique = true, length = 100)
    private String permalink;

    @Column(nullable = false, length = 100)
    private String titulo;

    @Column(length = 500)
    private String descripcion;

    @Column(nullable = false)
    private LocalDateTime limite;

    @ManyToMany
    @JoinTable(
            name = "votacion_pilotos",
            joinColumns = @JoinColumn(name = "votacion_id"),
            inverseJoinColumns = @JoinColumn(name = "piloto_id")
    )
    @ToString.Exclude
    private List<Piloto> pilotos = new ArrayList<>();

    @OneToMany(mappedBy = "votacion", cascade = CascadeType.ALL, orphanRemoval = true)
    @ToString.Exclude
    private List<Voto> votosEmitidos = new ArrayList<>();
}