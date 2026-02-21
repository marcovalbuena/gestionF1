package es.uah.f1portal.controller;

import es.uah.f1portal.model.Noticia;
import es.uah.f1portal.repository.NoticiaRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;


@Controller
@RequestMapping("/admin")
public class AdminController {

    @Autowired
    private es.uah.f1portal.repository.CircuitoRepository circuitoRepository;

    @Autowired
    private NoticiaRepository noticiaRepository;

    @Autowired
    private es.uah.f1portal.repository.VotacionRepository votacionRepository;
    @Autowired
    private es.uah.f1portal.repository.PilotoRepository pilotoRepository;

    @Autowired
    private es.uah.f1portal.repository.VotoRepository votoRepository;

    // --- DASHBOARD ---
    @GetMapping("/dashboard")
    public String dashboard() {
        return "admin/dashboard";
    }

    // --- GESTIÓN DE NOTICIAS ---

    // 1. Listar Noticias
    @GetMapping("/noticias")
    public String listarNoticias(Model model) {
        model.addAttribute("noticias", noticiaRepository.findAll());
        return "admin/noticias-lista";
    }

    // 2. Formulario Nueva Noticia
    @GetMapping("/noticias/nueva")
    public String formularioNoticia(Model model) {
        model.addAttribute("noticia", new Noticia());
        return "admin/noticias-form";
    }

    // 3. Guardar Noticia
    @PostMapping("/noticias/guardar")
    public String guardarNoticia(@ModelAttribute Noticia noticia) {
        // Generar permalink simple si viene vacío (básico)
        if (noticia.getPermalink() == null || noticia.getPermalink().isEmpty()) {
            noticia.setPermalink(noticia.getTitulo().toLowerCase().replace(" ", "-"));
        }
        noticiaRepository.save(noticia);
        return "redirect:/admin/noticias";
    }

    // 4. Borrar Noticia
    @GetMapping("/noticias/borrar/{id}")
    public String borrarNoticia(@PathVariable Long id) {
        noticiaRepository.deleteById(id);
        return "redirect:/admin/noticias";
    }

    @Autowired
    private es.uah.f1portal.repository.UsuarioRepository usuarioRepository; // Asegúrate de inyectar esto arriba

    // --- GESTIÓN DE USUARIOS ---

    // 1. Listar Usuarios Pendientes
    @GetMapping("/usuarios")
    public String listarPendientes(Model model) {
        model.addAttribute("usuarios", usuarioRepository.findByValidadoFalse());
        return "admin/usuarios-pendientes";
    }

    // 2. Validar Usuario (Aprobar y asignar rol)
    @PostMapping("/usuarios/validar")
    public String validarUsuario(@RequestParam Long id, @RequestParam String rol) {
        es.uah.f1portal.model.Usuario usuario = usuarioRepository.findById(id).orElse(null);
        if (usuario != null) {
            usuario.setValidado(true);
            usuario.setRol(es.uah.f1portal.model.Rol.valueOf(rol));
            usuarioRepository.save(usuario);
        }
        return "redirect:/admin/usuarios";
    }

    // 3. Rechazar/Borrar Usuario
    @GetMapping("/usuarios/borrar/{id}")
    public String borrarUsuario(@PathVariable Long id) {
        usuarioRepository.deleteById(id);
        return "redirect:/admin/usuarios";
    }

    // ===========================
    // GESTIÓN DE CIRCUITOS
    // ===========================

    @GetMapping("/circuitos")
    public String listarCircuitos(Model model) {
        model.addAttribute("circuitos", circuitoRepository.findAll());
        return "admin/circuitos-lista";
    }

    @GetMapping("/circuitos/nuevo")
    public String formCircuito(Model model) {
        model.addAttribute("circuito", new es.uah.f1portal.model.Circuito());
        return "admin/circuitos-form";
    }

    @PostMapping("/circuitos/guardar")
    public String guardarCircuito(@ModelAttribute es.uah.f1portal.model.Circuito circuito) {
        circuitoRepository.save(circuito);
        return "redirect:/admin/circuitos";
    }

    @GetMapping("/circuitos/borrar/{id}")
    public String borrarCircuito(@PathVariable Long id) {
        // En una app real, verificaríamos si está en el calendario antes de borrar
        circuitoRepository.deleteById(id);
        return "redirect:/admin/circuitos";
    }

    // ===========================
// GESTIÓN DE VOTACIONES
// ===========================

    @GetMapping("/votaciones")
    public String listarVotaciones(Model model) {
        model.addAttribute("votaciones", votacionRepository.findAll());
        return "admin/votaciones-lista";
    }

    @GetMapping("/votaciones/nueva")
    public String formVotacion(Model model) {
        model.addAttribute("votacion", new es.uah.f1portal.model.Votacion());
        // Pasamos TODOS los pilotos para que el admin elija quién participa
        model.addAttribute("todosLosPilotos", pilotoRepository.findAll());
        return "admin/votaciones-form";
    }

    @PostMapping("/votaciones/guardar")
    public String guardarVotacion(@ModelAttribute es.uah.f1portal.model.Votacion votacion) {
        if (votacion.getPermalink() == null || votacion.getPermalink().isEmpty()) {
            votacion.setPermalink(votacion.getTitulo().toLowerCase().replace(" ", "-") + "-" + System.currentTimeMillis());
        }
        votacionRepository.save(votacion);
        return "redirect:/admin/votaciones";
    }

    @GetMapping("/votaciones/resultados/{id}")
    public String verResultados(@PathVariable Long id, Model model) {
        es.uah.f1portal.model.Votacion votacion = votacionRepository.findById(id).orElse(null);
        if (votacion == null) return "redirect:/admin/votaciones";

        java.util.Map<String, Integer> conteo = new java.util.HashMap<>();

        for (es.uah.f1portal.model.Piloto p : votacion.getPilotos()) {
            conteo.put(p.getNombre() + " " + p.getApellidos(), 0);
        }

        for (es.uah.f1portal.model.Voto v : votacion.getVotosEmitidos()) {
            String nombre = v.getPiloto().getNombre() + " " + v.getPiloto().getApellidos();
            conteo.put(nombre, conteo.getOrDefault(nombre, 0) + 1);
        }

        model.addAttribute("votacion", votacion);
        model.addAttribute("resultados", conteo);

        return "admin/votaciones-resultados";
    }

    @GetMapping("/votaciones/borrar/{id}")
    public String borrarVotacion(@PathVariable Long id) {
        votacionRepository.deleteById(id);
        return "redirect:/admin/votaciones";
    }
}