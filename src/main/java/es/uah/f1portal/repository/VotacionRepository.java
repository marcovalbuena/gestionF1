package es.uah.f1portal.repository;

import es.uah.f1portal.model.Votacion;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface VotacionRepository extends JpaRepository<Votacion, Long> {
    Optional<Votacion> findByPermalink(String permalink);
}