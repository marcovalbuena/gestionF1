package es.uah.f1portal.repository;

import es.uah.f1portal.model.Votacion;
import es.uah.f1portal.model.Voto;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface VotoRepository extends JpaRepository<Voto, Long> {
    boolean existsByEmailAficionadoAndVotacion(String emailAficionado, Votacion votacion);
}