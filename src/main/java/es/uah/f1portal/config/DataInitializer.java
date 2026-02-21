package es.uah.f1portal.config;

import es.uah.f1portal.model.*;
import es.uah.f1portal.repository.*;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.crypto.password.PasswordEncoder;
import java.time.LocalDate;

import java.time.LocalDateTime;
import java.util.Arrays;
import java.util.List;

@Configuration
public class DataInitializer {

    @Autowired private UsuarioRepository usuarioRepository;
    @Autowired private EquipoRepository equipoRepository;
    @Autowired private PilotoRepository pilotoRepository;
    @Autowired private CocheRepository cocheRepository;
    @Autowired private CircuitoRepository circuitoRepository;
    @Autowired private NoticiaRepository noticiaRepository;
    @Autowired private VotacionRepository votacionRepository;
    @Autowired private PasswordEncoder passwordEncoder;

    @Bean
    public CommandLineRunner initData() {
        return args -> {
            if (equipoRepository.count() == 0) {
                System.out.println(">>> 🚀 INICIANDO CARGA DE DATOS: TEMPORADA 2026 (GENERADOR DINÁMICO)...");

                // ==========================================
                // 1. ESCUDERÍAS
                // ==========================================

                Equipo redbull = createEquipo("Oracle Red Bull Racing", "https://placehold.co/200x200/061922/FFCC00?text=Red+Bull", "@redbullracing");
                Equipo mercedes = createEquipo("Mercedes-AMG PETRONAS", "https://placehold.co/200x200/C0C0C0/00A19C?text=Mercedes", "@MercedesAMGF1");
                Equipo ferrari = createEquipo("Scuderia Ferrari HP", "https://placehold.co/200x200/DC0000/FFEA00?text=Ferrari", "@ScuderiaFerrari");
                Equipo mclaren = createEquipo("McLaren Formula 1 Team", "https://placehold.co/200x200/FF8000/000000?text=McLaren", "@McLarenF1");
                Equipo aston = createEquipo("Aston Martin Aramco", "https://placehold.co/200x200/006F62/FFFFFF?text=Aston+Martin", "@AstonMartinF1");
                Equipo alpine = createEquipo("BWT Alpine F1 Team", "https://placehold.co/200x200/0090FF/FD4BC7?text=Alpine", "@AlpineF1Team");
                Equipo williams = createEquipo("Williams Racing", "https://placehold.co/200x200/005AFF/FFFFFF?text=Williams", "@WilliamsRacing");
                Equipo rb = createEquipo("Visa Cash App RB", "https://placehold.co/200x200/122F5F/FFFFFF?text=VCARB", "@visacashapprb");
                Equipo sauber = createEquipo("Stake F1 Team Kick Sauber", "https://placehold.co/200x200/52E252/000000?text=Kick+Sauber", "@stakef1team");
                Equipo haas = createEquipo("MoneyGram Haas F1 Team", "https://placehold.co/200x200/FFFFFF/E6002B?text=Haas", "@HaasF1Team");

                // ==========================================
                // 2. USUARIOS
                // ==========================================

                createUsuario("Super Admin", "admin", "admin@f1.com", "admin123", Rol.ROLE_ADMIN, null);

                // Jefes de Equipo
                createUsuario("Christian Horner", "redbull", "boss@rb.com", "1234", Rol.ROLE_RESPONSABLE, redbull);
                createUsuario("Toto Wolff", "mercedes", "boss@merc.com", "1234", Rol.ROLE_RESPONSABLE, mercedes);
                createUsuario("Fred Vasseur", "ferrari", "boss@ferrari.com", "1234", Rol.ROLE_RESPONSABLE, ferrari);
                createUsuario("Andrea Stella", "mclaren", "boss@mclaren.com", "1234", Rol.ROLE_RESPONSABLE, mclaren);
                createUsuario("Mike Krack", "aston", "boss@aston.com", "1234", Rol.ROLE_RESPONSABLE, aston);
                createUsuario("Bruno Famin", "alpine", "boss@alpine.com", "1234", Rol.ROLE_RESPONSABLE, alpine);
                createUsuario("James Vowles", "williams", "boss@williams.com", "1234", Rol.ROLE_RESPONSABLE, williams);
                createUsuario("Laurent Mekies", "vcarb", "boss@vcarb.com", "1234", Rol.ROLE_RESPONSABLE, rb);
                createUsuario("Alessandro Alunni", "sauber", "boss@sauber.com", "1234", Rol.ROLE_RESPONSABLE, sauber);
                createUsuario("Ayao Komatsu", "haas", "boss@haas.com", "1234", Rol.ROLE_RESPONSABLE, haas);

                createUsuario("Aficionado Invitado", "fan", "fan@gmail.com", "1234", Rol.ROLE_AFICIONADO, null);

                // ==========================================
                // 3. PILOTOS
                // ==========================================

                Piloto ver = createPiloto("Max", "Verstappen", "VER", 1, "Paises Bajos", redbull,
                        "https://media.formula1.com/d_driver_fallback_image.png/content/dam/fom-website/drivers/M/MAXVER01_Max_Verstappen/maxver01.png");
                Piloto per = createPiloto("Sergio", "Perez", "PER", 11, "Mexico", redbull,
                        "https://media.formula1.com/d_driver_fallback_image.png/content/dam/fom-website/drivers/S/SERPER01_Sergio_Perez/serper01.png");

                Piloto rus = createPiloto("George", "Russell", "RUS", 63, "Reino Unido", mercedes,
                        "https://media.formula1.com/d_driver_fallback_image.png/content/dam/fom-website/drivers/G/GEORUS01_George_Russell/georus01.png");
                Piloto ant = createPiloto("Kimi", "Antonelli", "ANT", 12, "Italia", mercedes,
                        "https://upload.wikimedia.org/wikipedia/commons/thumb/1/12/Kimi_Antonelli_2024.jpg/400px-Kimi_Antonelli_2024.jpg");

                Piloto lec = createPiloto("Charles", "Leclerc", "LEC", 16, "Monaco", ferrari,
                        "https://media.formula1.com/d_driver_fallback_image.png/content/dam/fom-website/drivers/C/CHALEC01_Charles_Leclerc/chalec01.png");
                Piloto ham = createPiloto("Lewis", "Hamilton", "HAM", 44, "Reino Unido", ferrari,
                        "https://media.formula1.com/d_driver_fallback_image.png/content/dam/fom-website/drivers/L/LEWHAM01_Lewis_Hamilton/lewham01.png");

                Piloto nor = createPiloto("Lando", "Norris", "NOR", 4, "Reino Unido", mclaren,
                        "https://media.formula1.com/d_driver_fallback_image.png/content/dam/fom-website/drivers/L/LANNOR01_Lando_Norris/lannor01.png");
                Piloto pia = createPiloto("Oscar", "Piastri", "PIA", 81, "Australia", mclaren,
                        "https://media.formula1.com/d_driver_fallback_image.png/content/dam/fom-website/drivers/O/OSCPIA01_Oscar_Piastri/oscpia01.png");

                Piloto alo = createPiloto("Fernando", "Alonso", "ALO", 14, "España", aston,
                        "https://media.formula1.com/d_driver_fallback_image.png/content/dam/fom-website/drivers/F/FERALO01_Fernando_Alonso/feralo01.png");
                Piloto str = createPiloto("Lance", "Stroll", "STR", 18, "Canada", aston,
                        "https://media.formula1.com/d_driver_fallback_image.png/content/dam/fom-website/drivers/L/LANSTR01_Lance_Stroll/lanstr01.png");

                createPiloto("Pierre", "Gasly", "GAS", 10, "Francia", alpine,
                        "https://media.formula1.com/d_driver_fallback_image.png/content/dam/fom-website/drivers/P/PIEGAS01_Pierre_Gasly/piegas01.png");
                createPiloto("Jack", "Doohan", "DOO", 61, "Australia", alpine,
                        "https://media.formula1.com/d_driver_fallback_image.png/content/dam/fom-website/drivers/J/JACDOO01_Jack_Doohan/jacdoo01.png");

                createPiloto("Alex", "Albon", "ALB", 23, "Tailandia", williams,
                        "https://media.formula1.com/d_driver_fallback_image.png/content/dam/fom-website/drivers/A/ALEALB01_Alexander_Albon/alealb01.png");
                Piloto sai = createPiloto("Carlos", "Sainz", "SAI", 55, "España", williams,
                        "https://media.formula1.com/d_driver_fallback_image.png/content/dam/fom-website/drivers/C/CARSAI01_Carlos_Sainz/carsai01.png");

                createPiloto("Yuki", "Tsunoda", "TSU", 22, "Japon", rb,
                        "https://media.formula1.com/d_driver_fallback_image.png/content/dam/fom-website/drivers/Y/YUKTSU01_Yuki_Tsunoda/yuktsu01.png");
                createPiloto("Liam", "Lawson", "LAW", 30, "Nueva Zelanda", rb,
                        "https://media.formula1.com/d_driver_fallback_image.png/content/dam/fom-website/drivers/L/LIALAW01_Liam_Lawson/lialaw01.png");

                createPiloto("Nico", "Hulkenberg", "HUL", 27, "Alemania", sauber,
                        "https://media.formula1.com/d_driver_fallback_image.png/content/dam/fom-website/drivers/N/NICHUL01_Nico_Hulkenberg/nichul01.png");
                createPiloto("Gabriel", "Bortoleto", "BOR", 5, "Brasil", sauber,
                        "https://upload.wikimedia.org/wikipedia/commons/thumb/c/cd/Gabriel_Bortoleto_Red_Bull_Ring_2022.jpg/400px-Gabriel_Bortoleto_Red_Bull_Ring_2022.jpg");

                createPiloto("Esteban", "Ocon", "OCO", 31, "Francia", haas,
                        "https://media.formula1.com/d_driver_fallback_image.png/content/dam/fom-website/drivers/E/ESTOCO01_Esteban_Ocon/estoco01.png");
                createPiloto("Oliver", "Bearman", "BEA", 87, "Reino Unido", haas,
                        "https://media.formula1.com/d_driver_fallback_image.png/content/dam/fom-website/drivers/O/OLIBEA01_Oliver_Bearman/olibea01.png");

                // ==========================================
                // 4. COCHES
                // ==========================================

                createCoche("RB21", "RB-26-01", 33.5, 0.025, 0.045, 0.065, redbull);
                createCoche("W16 E Performance", "W16-01", 34.1, 0.022, 0.042, 0.062, mercedes);
                createCoche("Ferrari SF-25", "SF25-01", 34.0, 0.023, 0.043, 0.063, ferrari);
                createCoche("MCL39", "MCL-26-A", 33.9, 0.024, 0.044, 0.064, mclaren);
                createCoche("AMR25", "AMR-26-01", 34.2, 0.021, 0.041, 0.061, aston);
                createCoche("A525", "ALP-26", 34.5, 0.020, 0.040, 0.060, alpine);
                createCoche("FW47", "WIL-26", 34.4, 0.021, 0.040, 0.060, williams);
                createCoche("VCARB 02", "VC-26", 34.3, 0.022, 0.042, 0.061, rb);
                createCoche("C45", "KICK-26", 34.6, 0.019, 0.039, 0.059, sauber);
                createCoche("VF-25", "VF-26", 34.7, 0.019, 0.038, 0.058, haas);

                // ==========================================
                // 5. CIRCUITOS
                // ==========================================

                createCircuito("Bahrain International Circuit", "Sakhir", "Bahrein", 57, 5412, 6, 4, 5, LocalDate.of(2026, 3, 1));
                createCircuito("Jeddah Corniche Circuit", "Jeddah", "Arabia Saudi", 50, 6174, 2, 8, 17, LocalDate.of(2026, 3, 8));
                createCircuito("Albert Park", "Melbourne", "Australia", 58, 5278, 4, 6, 4, LocalDate.of(2026, 3, 22));
                createCircuito("Suzuka Circuit", "Suzuka", "Japon", 53, 5807, 5, 8, 5, LocalDate.of(2026, 4, 5));
                createCircuito("Circuit de Monaco", "Montecarlo", "Monaco", 78, 3337, 12, 5, 2, LocalDate.of(2026, 5, 24));
                createCircuito("Circuit de Barcelona-Catalunya", "Montmelo", "España", 66, 4657, 5, 6, 5, LocalDate.of(2026, 6, 21));
                createCircuito("Silverstone", "Silverstone", "UK", 52, 5891, 4, 7, 7, LocalDate.of(2026, 7, 5));
                createCircuito("Monza", "Monza", "Italia", 53, 5793, 3, 4, 4, LocalDate.of(2026, 9, 6));
                createCircuito("Interlagos", "Sao Paulo", "Brasil", 71, 4309, 6, 5, 4, LocalDate.of(2026, 11, 8));
                // ==========================================
                // 6. NOTICIAS
                // ==========================================

                // 1. Temporada Nueva
                createNoticia("¡Arranca la Temporada 2026!",
                        "Los motores vuelven a rugir. Este año promete ser el más igualado de la década. ¿Podrá Ferrari destronar a Red Bull?",
                        "https://placehold.co/800x450/333333/FFFFFF?text=F1+Season+2026+Start");

                // 2. Alonso
                createNoticia("Alonso vuela en los libres",
                        "Fernando Alonso ha marcado el mejor tiempo en los libres de Bahréin con su nuevo Aston Martin AMR25.",
                        "https://placehold.co/800x450/006F62/FFFFFF?text=Alonso+P1+Aston+Martin");

                // 3. Hamilton
                createNoticia("Hamilton se estrena de rojo",
                        "Las primeras imágenes de Lewis Hamilton con el mono de Ferrari han dado la vuelta al mundo. El heptacampeón busca su octavo título.",
                        "https://placehold.co/800x450/DC0000/FFFFFF?text=Hamilton+Ferrari+Debut");

                // 4. Madrid GP
                createNoticia("Madrid GP: Obras avanzadas",
                        "La organización ha confirmado que el circuito semi-urbano de IFEMA avanza según lo previsto para 2027.",
                        "https://placehold.co/800x450/000044/FFFFFF?text=Madrid+GP+Circuit");

                // 5. Red Bull
                createNoticia("Verstappen avisa: 'Queremos todo'",
                        "Max Verstappen no baja el ritmo. En la presentación del RB21, el campeón del mundo dejó claro que su hambre de victoria sigue intacta.",
                        "https://placehold.co/800x450/061922/FFCC00?text=Verstappen+RB21+Launch");

                // 6. McLaren
                createNoticia("McLaren amenaza el podio",
                        "Lando Norris confía en que el paquete de mejoras de McLaren les permita luchar por victorias desde el inicio.",
                        "https://placehold.co/800x450/FF8000/000000?text=McLaren+Updates");

                // 7. Williams
                createNoticia("Sainz lidera la revolución de Williams",
                        "Carlos Sainz llega a Grove con la misión de devolver a Williams a la gloria. 'El proyecto es a largo plazo', comentó.",
                        "https://placehold.co/800x450/005AFF/FFFFFF?text=Sainz+Williams+Racing");

                // 8. Trofeo
                createNoticia("El trofeo más deseado",
                        "Se desvela el nuevo diseño del trofeo para el campeón del mundo de 2026.",
                        "https://placehold.co/800x450/D4AF37/000000?text=New+World+Champion+Trophy");

                // 9. Técnica
                createNoticia("Claves del Reglamento 2026",
                        "La FIA ha publicado las aclaraciones sobre el uso del nuevo sistema de energía eléctrica para 2026.",
                        "https://placehold.co/800x450/555555/FFFFFF?text=FIA+Technical+Regulations");

                // 10. Alpine
                createNoticia("Alpine busca estabilidad",
                        "Tras un invierno convulso, Alpine presenta un coche conservador para Gasly y Doohan.",
                        "https://placehold.co/800x450/FD4BC7/FFFFFF?text=Alpine+A525+Reveal");

                // 11. Haas
                createNoticia("Haas sorprende con su velocidad",
                        "El equipo americano ha registrado las velocidades más altas en la trampa de velocidad.",
                        "https://placehold.co/800x450/FFFFFF/E6002B?text=Haas+Top+Speed");

                // 12. Neumáticos
                createNoticia("Pirelli trae compuestos más blandos",
                        "Pirelli ha confirmado que la gama de neumáticos 2026 será un grado más blanda.",
                        "https://placehold.co/800x450/000000/FFFF00?text=Pirelli+2026+Tyres");


                // ==========================================
                // 7. VOTACIONES
                // ==========================================

                createVotacion("¿Quién ganará el Mundial 2026?",
                        "Vota por tu favorito para llevarse el título de pilotos este año.",
                        LocalDateTime.now().plusMonths(6),
                        Arrays.asList(ver, ham, lec, nor, alo, sai));

                createVotacion("Piloto del Día - GP Bahréin",
                        "Vota por el mejor piloto de la carrera",
                        LocalDateTime.now().minusDays(1),
                        Arrays.asList(ver, per, sai, rus));

                System.out.println(">>> ✅ CARGA DE DATOS COMPLETADA CON ÉXITO");
            }
        };
    }

    // --- MÉTODOS ---
    private Equipo createEquipo(String nombre, String logo, String twitter) {
        Equipo e = new Equipo();
        e.setNombre(nombre);
        e.setLogo(logo);
        e.setTwitter(twitter);
        return equipoRepository.save(e);
    }

    private void createUsuario(String nombre, String username, String email, String pass, Rol rol, Equipo equipo) {
        Usuario u = new Usuario();
        u.setNombre(nombre);
        u.setUsername(username);
        u.setEmail(email);
        u.setPassword(passwordEncoder.encode(pass));
        u.setRol(rol);
        u.setValidado(true);
        u.setEquipo(equipo);
        usuarioRepository.save(u);
    }

    private Piloto createPiloto(String nombre, String apellidos, String siglas, Integer dorsal, String pais, Equipo equipo, String imagen) {
        Piloto p = new Piloto();
        p.setNombre(nombre);
        p.setApellidos(apellidos);
        p.setSiglas(siglas);
        p.setDorsal(dorsal);
        p.setPais(pais);
        p.setEquipo(equipo);
        p.setImagen(imagen);
        return pilotoRepository.save(p);
    }

    private void createCoche(String nombre, String codigo, Double consumo, Double ersL, Double ersM, Double ersR, Equipo equipo) {
        Coche c = new Coche();
        c.setNombre(nombre);
        c.setCodigo(codigo);
        c.setConsumo(consumo);
        c.setErsCurvaLenta(ersL);
        c.setErsCurvaMedia(ersM);
        c.setErsCurvaRapida(ersR);
        c.setEquipo(equipo);
        cocheRepository.save(c);
    }

    private void createCircuito(String nombre, String ciudad, String pais, Integer vueltas, Integer longitud, int cL, int cM, int cR, LocalDate fecha) {
        Circuito c = new Circuito();
        c.setNombre(nombre);
        c.setCiudad(ciudad);
        c.setPais(pais);
        c.setNumeroVueltas(vueltas);
        c.setLongitud(longitud);
        c.setCurvasLentas(cL);
        c.setCurvasMedias(cM);
        c.setCurvasRapidas(cR);
        c.setFecha(fecha);
        circuitoRepository.save(c);
    }

    private void createNoticia(String titulo, String texto, String imagen) {
        Noticia n = new Noticia();
        n.setTitulo(titulo);
        n.setTexto(texto);
        n.setImagen(imagen);
        n.setPermalink("noticia-" + System.nanoTime());
        noticiaRepository.save(n);
    }

    private void createVotacion(String titulo, String desc, LocalDateTime limite, List<Piloto> pilotos) {
        Votacion v = new Votacion();
        v.setTitulo(titulo);
        v.setDescripcion(desc);
        v.setLimite(limite);
        v.setPilotos(pilotos);
        v.setPermalink("votacion-" + System.nanoTime());

        votacionRepository.save(v);
    }
}