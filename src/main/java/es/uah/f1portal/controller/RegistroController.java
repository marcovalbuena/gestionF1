package es.uah.f1portal.controller;

import es.uah.f1portal.model.Rol;
import es.uah.f1portal.model.Usuario;
import es.uah.f1portal.repository.UsuarioRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.servlet.mvc.support.RedirectAttributes; // <--- IMPORTANTE

@Controller
public class RegistroController {

    @Autowired private UsuarioRepository usuarioRepository;
    @Autowired private PasswordEncoder passwordEncoder;

    @GetMapping("/registro")
    public String registroForm(Model model) {
        model.addAttribute("usuario", new Usuario());
        return "registro";
    }

    @PostMapping("/registro")
    public String guardarUsuario(@ModelAttribute Usuario usuario,
                                 RedirectAttributes redirectAttributes) { // <--- Inyectamos esto

        System.out.println(">>> PROCESANDO REGISTRO...");

        if (usuarioRepository.findByUsername(usuario.getUsername()).isPresent()) {
            System.out.println(">>> ERROR: Usuario existe");
            return "registro";
        }

        // 2. Guardar
        usuario.setPassword(passwordEncoder.encode(usuario.getPassword()));
        usuario.setValidado(false);
        usuario.setRol(Rol.ROLE_AFICIONADO);
        usuarioRepository.save(usuario);

        redirectAttributes.addFlashAttribute("mensajeRegistro", "¡Cuenta creada! Espera a que un Administrador te valide.");

        return "redirect:/login";     }
}