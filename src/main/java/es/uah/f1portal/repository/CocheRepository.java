package es.uah.f1portal.repository;

import es.uah.f1portal.model.Coche;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface CocheRepository extends JpaRepository<Coche, Long> {
    boolean existsByCodigo(String codigo);
}