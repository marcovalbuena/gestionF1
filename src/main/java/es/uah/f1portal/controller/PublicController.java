package es.uah.f1portal.controller;

import es.uah.f1portal.model.Noticia;
import es.uah.f1portal.model.Piloto;
import es.uah.f1portal.model.Votacion;
import es.uah.f1portal.model.Voto;
import es.uah.f1portal.repository.CircuitoRepository; // <--- Importante
import es.uah.f1portal.repository.NoticiaRepository;
import es.uah.f1portal.repository.PilotoRepository;
import es.uah.f1portal.repository.VotacionRepository;
import es.uah.f1portal.repository.VotoRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import java.time.LocalDateTime;
import java.util.Optional;

@Controller
public class PublicController {

    @Autowired
    private NoticiaRepository noticiaRepository;

    @Autowired
    private VotacionRepository votacionRepository;

    @Autowired
    private VotoRepository votoRepository;

    @Autowired
    private PilotoRepository pilotoRepository;

    @Autowired
    private CircuitoRepository circuitoRepository; // <--- Nueva inyección para el calendario

    // --- PÁGINA DE INICIO ---
    @GetMapping("/")
    public String inicio(Model model) {
        model.addAttribute("noticias", noticiaRepository.findAll());
        return "inicio";
    }

    // --- DETALLE DE NOTICIA ---
    @GetMapping("/noticias/{permalink}")
    public String verNoticia(@PathVariable String permalink, Model model) {
        Optional<Noticia> noticiaOpt = noticiaRepository.findByPermalink(permalink);

        if (noticiaOpt.isPresent()) {
            model.addAttribute("noticia", noticiaOpt.get());
            return "noticia-detalle";
        } else {
            return "redirect:/";
        }
    }

    // --- CALENDARIO (MÉTODO ÚNICO) ---
    @GetMapping("/calendario")
    public String calendario(Model model) {
        // Carga los circuitos de la base de datos
        model.addAttribute("circuitos", circuitoRepository.findAll());
        return "calendario";
    }

    // --- LISTADO DE VOTACIONES ---
    @GetMapping("/votaciones")
    public String listaVotaciones(Model model) {
        model.addAttribute("votaciones", votacionRepository.findAll());
        return "votaciones";
    }

    // --- DETALLE PARA VOTAR ---
    @GetMapping("/votaciones/{permalink}")
    public String detalleVotacion(@PathVariable String permalink, Model model) {
        Optional<Votacion> vOpt = votacionRepository.findByPermalink(permalink);

        if (vOpt.isPresent()) {
            Votacion votacion = vOpt.get();
            model.addAttribute("votacion", votacion);

            // COMPROBACIÓN: Si la fecha ya pasó
            if (votacion.getLimite().isBefore(LocalDateTime.now())) {
                model.addAttribute("error", "⛔ Esta votación ya ha finalizado. No se admiten más votos.");
                model.addAttribute("deshabilitado", true);
            } else {
                model.addAttribute("deshabilitado", false);
            }

            return "votar-detalle"; // Siempre vamos a la vista, pase lo que pase
        }

        return "redirect:/votaciones";
    }
    // --- PROCESAR VOTO ---
    @PostMapping("/votaciones/votar")
    public String emitirVoto(@RequestParam Long votacionId,
                             @RequestParam Long pilotoId,
                             @RequestParam String nombre,
                             @RequestParam String email,
                             RedirectAttributes redirectAttributes) {

        Votacion votacion = votacionRepository.findById(votacionId).orElse(null);
        Piloto piloto = pilotoRepository.findById(pilotoId).orElse(null);

        if (votacion == null || piloto == null) return "redirect:/votaciones";

        if (votoRepository.existsByEmailAficionadoAndVotacion(email, votacion)) {
            redirectAttributes.addFlashAttribute("error", "El usuario ya votó o el correo ya está registrado en esta votación.");
            return "redirect:/votaciones";
        }

        Voto voto = new Voto();
        voto.setVotacion(votacion);
        voto.setPiloto(piloto);
        voto.setNombreAficionado(nombre);
        voto.setEmailAficionado(email);
        votoRepository.save(voto);

        redirectAttributes.addFlashAttribute("exito", "¡El voto fue exitoso!");
        return "redirect:/votaciones";
    }
}