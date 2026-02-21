package es.uah.f1portal.service;

import es.uah.f1portal.model.Usuario;
import es.uah.f1portal.repository.UsuarioRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

import java.util.Collections;

@Service
public class UsuarioDetailsServiceImpl implements UserDetailsService {

    @Autowired
    private UsuarioRepository usuarioRepository;

    @Override
    public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {
        // 1. Buscamos el usuario en la DB
        Usuario usuario = usuarioRepository.findByUsername(username)
                .orElseThrow(() -> new UsernameNotFoundException("Usuario no encontrado: " + username));

        // 2. Convertimos el Rol (Enum) a Authority de Spring
        GrantedAuthority authority = new SimpleGrantedAuthority(usuario.getRol().name());

        // 3. Devolvemos el objeto User de Spring Security
        // Mapeamos nuestro campo 'validado' a 'enabled' de Spring.
        // Si validado es false, Spring bloqueará el login automáticamente.
        return new User(
                usuario.getUsername(),
                usuario.getPassword(),
                usuario.isValidado(), // enabled
                true, // accountNonExpired
                true, // credentialsNonExpired
                true, // accountNonLocked
                Collections.singletonList(authority)
        );
    }
}