package es.uah.f1portal.model;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Entity
@Table(name = "votos")
public class Voto {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String nombreAficionado;

    @Column(nullable = false)
    private String emailAficionado;

    // A qué piloto votó
    @ManyToOne
    @JoinColumn(name = "piloto_id", nullable = false)
    private Piloto piloto;

    // A qué votación pertenece el voto
    @ManyToOne
    @JoinColumn(name = "votacion_id", nullable = false)
    private Votacion votacion;
}