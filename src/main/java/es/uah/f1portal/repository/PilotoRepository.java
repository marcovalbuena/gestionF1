package es.uah.f1portal.repository;

import es.uah.f1portal.model.Piloto;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface PilotoRepository extends JpaRepository<Piloto, Long> {
    boolean existsBySiglas(String siglas);
    boolean existsByDorsal(Integer dorsal);
}