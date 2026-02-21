package es.uah.f1portal.repository;

import es.uah.f1portal.model.Noticia;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface NoticiaRepository extends JpaRepository<Noticia, Long> {
    Optional<Noticia> findByPermalink(String permalink);
}