# Ejemplo: Sistema de Biblioteca con Spring Boot

## 1. Controlador REST
```java
@RestController
@RequestMapping("/api/biblioteca")
public class BibliotecaController {
    
    @Autowired
    private BibliotecaService bibliotecaService;
    
    @GetMapping("/materiales")
    public List<MaterialBiblioteca> obtenerTodosMateriales() {
        return bibliotecaService.obtenerTodos();
    }
    
    @PostMapping("/libro")
    public Libro crearLibro(@RequestBody Libro libro) {
        return bibliotecaService.guardarLibro(libro);
    }
    
    @GetMapping("/libro/{id}")
    public Libro obtenerLibro(@PathVariable Long id) {
        return bibliotecaService.buscarLibroPorId(id);
    }
}
```

## 2. Servicio de Negocio
```java
@Service
public class BibliotecaService {
    
    @Autowired
    private LibroRepository libroRepository;
    
    public List<MaterialBiblioteca> obtenerTodos() {
        // Lógica de negocio
        return libroRepository.findAll();
    }
    
    public Libro guardarLibro(Libro libro) {
        // Validaciones y lógica
        return libroRepository.save(libro);
    }
}
```

## 3. Repositorio (Acceso a Datos)
```java
@Repository
public interface LibroRepository extends JpaRepository<Libro, Long> {
    
    List<Libro> findByGenero(String genero);
    List<Libro> findByAutorContaining(String autor);
    
    @Query("SELECT l FROM Libro l WHERE l.año > :año")
    List<Libro> encontrarLibrosRecientes(@Param("año") int año);
}
```

## 4. Entidad JPA
```java
@Entity
@Table(name = "libros")
public class Libro extends MaterialBiblioteca {
    
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    
    @Column(name = "genero")
    private String genero;
    
    // Constructores, getters, setters
}
```

## 5. Configuración de Base de Datos (application.yml)
```yaml
spring:
  datasource:
    url: jdbc:h2:mem:biblioteca
    driver-class-name: org.h2.Driver
    username: sa
    password: 
  
  jpa:
    hibernate:
      ddl-auto: create-drop
    show-sql: true
    
  h2:
    console:
      enabled: true
```

## 6. Endpoints Disponibles
- GET /api/biblioteca/materiales - Obtener todos los materiales
- POST /api/biblioteca/libro - Crear un nuevo libro
- GET /api/biblioteca/libro/1 - Obtener libro por ID
- GET /h2-console - Consola de base de datos H2
