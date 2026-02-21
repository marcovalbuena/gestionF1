package es.uah.f1portal.controller;

import es.uah.f1portal.model.Coche;
import es.uah.f1portal.model.Equipo;
import es.uah.f1portal.model.Piloto;
import es.uah.f1portal.model.Usuario;
import es.uah.f1portal.repository.CocheRepository;
import es.uah.f1portal.repository.EquipoRepository;
import es.uah.f1portal.repository.PilotoRepository;
import es.uah.f1portal.repository.UsuarioRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.security.Principal;

@Controller
@RequestMapping("/equipo")
public class EquipoController {

    @Autowired
    private EquipoRepository equipoRepository;

    @Autowired
    private UsuarioRepository usuarioRepository;

    @Autowired
    private PilotoRepository pilotoRepository;

    @Autowired
    private CocheRepository cocheRepository;

    @Autowired
    private es.uah.f1portal.service.SimulacionService simulacionService;

    @Autowired
    private es.uah.f1portal.repository.CircuitoRepository circuitoRepository;

    private Usuario getUsuarioLogueado(Principal principal) {
        return usuarioRepository.findByUsername(principal.getName()).orElse(null);
    }

    @ModelAttribute
    public void populateModel(Principal principal, Model model) {
        Usuario usuario = usuarioRepository.findByUsername(principal.getName()).orElse(null);
        if (usuario != null && usuario.getEquipo() != null) {
            model.addAttribute("equipo", usuario.getEquipo());
        }
    }

    // --- DASHBOARD ---
    @GetMapping("")
    public String index(Principal principal, Model model) {
        Usuario usuario = getUsuarioLogueado(principal);
        if (usuario.getEquipo() == null) return "redirect:/equipo/nuevo";

        model.addAttribute("equipo", usuario.getEquipo());
        return "equipo/dashboard";
    }

    // --- CREAR EQUIPO ---
    @GetMapping("/nuevo")
    public String formularioNuevoEquipo(Principal principal, Model model) {
        Usuario usuario = getUsuarioLogueado(principal);
        if (usuario.getEquipo() != null) return "redirect:/equipo";
        model.addAttribute("equipo", new Equipo());
        return "equipo/crear-form";
    }

    @PostMapping("/guardar")
    public String guardarEquipo(@ModelAttribute Equipo equipo, Principal principal) {
        Usuario usuario = getUsuarioLogueado(principal);
        if (usuario.getEquipo() == null) {
            Equipo equipoGuardado = equipoRepository.save(equipo);
            usuario.setEquipo(equipoGuardado);
            usuarioRepository.save(usuario);
        }
        return "redirect:/equipo";
    }

    // --- GESTIÓN DE PILOTOS ---

    @GetMapping("/pilotos")
    public String listarPilotos(Principal principal, Model model) {
        Usuario usuario = getUsuarioLogueado(principal);
        if (usuario.getEquipo() == null) return "redirect:/equipo";

        model.addAttribute("pilotos", usuario.getEquipo().getPilotos());
        return "equipo/pilotos-lista";
    }

    @GetMapping("/pilotos/nuevo")
    public String formPiloto(Model model) {
        model.addAttribute("piloto", new Piloto());
        return "equipo/pilotos-form";
    }

    @PostMapping("/pilotos/guardar")
    public String guardarPiloto(@ModelAttribute Piloto piloto, Principal principal, Model model) {
        Usuario usuario = getUsuarioLogueado(principal);

        // Validaciones de siglas
        if (pilotoRepository.existsBySiglas(piloto.getSiglas())) {
            model.addAttribute("error", "Las siglas " + piloto.getSiglas() + " ya están en uso.");
            return "equipo/pilotos-form";
        }
        if (pilotoRepository.existsByDorsal(piloto.getDorsal())) {
            model.addAttribute("error", "El dorsal " + piloto.getDorsal() + " ya está ocupado.");
            return "equipo/pilotos-form";
        }

        // Asignar al equipo actual
        piloto.setEquipo(usuario.getEquipo());
        pilotoRepository.save(piloto);
        return "redirect:/equipo/pilotos";
    }

    @GetMapping("/pilotos/borrar/{id}")
    public String borrarPiloto(@PathVariable Long id, Principal principal) {
        Usuario usuario = getUsuarioLogueado(principal);
        Piloto piloto = pilotoRepository.findById(id).orElse(null);

        // Seguridad: Solo borrar si el piloto pertenece a mi equipo
        if (piloto != null && piloto.getEquipo().getId().equals(usuario.getEquipo().getId())) {
            pilotoRepository.delete(piloto);
        }
        return "redirect:/equipo/pilotos";
    }

    // --- GESTIÓN DE COCHES ---

    @GetMapping("/coches")
    public String listarCoches(Principal principal, Model model) {
        Usuario usuario = getUsuarioLogueado(principal);
        if (usuario.getEquipo() == null) return "redirect:/equipo";

        model.addAttribute("coches", usuario.getEquipo().getCoches());
        return "equipo/coches-lista";
    }

    @GetMapping("/coches/nuevo")
    public String formCoche(Model model) {
        model.addAttribute("coche", new Coche());
        return "equipo/coches-form";
    }

    @PostMapping("/coches/guardar")
    public String guardarCoche(@ModelAttribute Coche coche, Principal principal, Model model) {
        Usuario usuario = getUsuarioLogueado(principal);

        // Validación código
        if (cocheRepository.existsByCodigo(coche.getCodigo())) {
            model.addAttribute("error", "El código técnico " + coche.getCodigo() + " ya existe.");
            return "equipo/coches-form";
        }

        // Asignar al equipo
        coche.setEquipo(usuario.getEquipo());
        cocheRepository.save(coche);
        return "redirect:/equipo/coches";
    }

    @GetMapping("/coches/borrar/{id}")
    public String borrarCoche(@PathVariable Long id, Principal principal) {
        Usuario usuario = getUsuarioLogueado(principal);
        Coche coche = cocheRepository.findById(id).orElse(null);

        // Seguridad: Solo borrar si es de mi equipo
        if (coche != null && coche.getEquipo().getId().equals(usuario.getEquipo().getId())) {
            cocheRepository.delete(coche);
        }
        return "redirect:/equipo/coches";
    }

    // --- HERRAMIENTAS DE SIMULACIÓN ---

    @GetMapping("/calculadora")
    public String calculadora(Principal principal, Model model) {
        Usuario usuario = getUsuarioLogueado(principal);
        if (usuario.getEquipo() == null) return "redirect:/equipo";

        // Pasamos los coches del equipo y todos los circuitos para elegir
        model.addAttribute("coches", usuario.getEquipo().getCoches());
        model.addAttribute("circuitos", circuitoRepository.findAll());
        return "equipo/calculadora";
    }

    @PostMapping("/calculadora/simular")
    public String procesarSimulacion(@RequestParam Long cocheId,
                                     @RequestParam Long circuitoId,
                                     Model model,
                                     Principal principal) {
        Usuario usuario = getUsuarioLogueado(principal);

        // Recuperar entidades
        Coche coche = cocheRepository.findById(cocheId).orElse(null);
        es.uah.f1portal.model.Circuito circuito = circuitoRepository.findById(circuitoId).orElse(null);

        // Seguridad
        if (coche == null || circuito == null || !coche.getEquipo().getId().equals(usuario.getEquipo().getId())) {
            return "redirect:/equipo/calculadora";
        }

        // Realizar cálculos usando el servicio
        model.addAttribute("datosCombustible", simulacionService.calcularCombustible(coche, circuito));
        model.addAttribute("datosERS", simulacionService.calcularERS(coche, circuito));

        // Devolver datos a la vista para mostrarlos
        model.addAttribute("simulacionRealizada", true);
        model.addAttribute("cocheSeleccionado", coche);
        model.addAttribute("circuitoSeleccionado", circuito);

        // Recargar listas para el formulario
        model.addAttribute("coches", usuario.getEquipo().getCoches());
        model.addAttribute("circuitos", circuitoRepository.findAll());

        return "equipo/calculadora";
    }
}