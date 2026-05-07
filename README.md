📘 Projet Spring Boot — Tests REST avec MockMvc
🎯 Description

Ce projet est une application Spring Boot de gestion des employés avec :

API REST (EmployeController)
Couche service (EmployeService)
Base de données en mémoire H2
Tests unitaires et tests d’intégration REST avec MockMvc
Validation des données avec Bean Validation
🧱 Technologies utilisées
Java 21+
Spring Boot 3.5.x
Spring Web MVC
Spring Data JPA
H2 Database
Bean Validation (Jakarta Validation)
JUnit 5
Mockito
MockMvc
📁 Structure du projet
src/main/java/com/hotel/reservation
│
├── controller
│   └── EmployeController.java
│
├── dto
│   └── EmployeDTO.java
│
├── model
│   └── Employe.java
│
├── repository
│   └── EmployeRepository.java
│
├── service
│   ├── EmployeService.java
│   └── EmployeServiceImpl.java
│
├── exception
│   ├── EmploiNotFoundException.java
│   └── GlobalExceptionHandler.java
│
└── ReservationApplication.java
📦 DTO — EmployeDTO
package com.hotel.reservation.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Positive;

public class EmployeDTO {

    @NotBlank
    private String nom;

    @Positive
    private double salaire;

    private String departement;

    // getters & setters
}
🧠 API REST — EmployeController
@RestController
@RequestMapping("/api/employes")
public class EmployeController {

    private final EmployeService service;

    public EmployeController(EmployeService service) {
        this.service = service;
    }

    @GetMapping
    public List<Employe> listerTous() {
        return service.findAll();
    }

    @GetMapping("/{id}")
    public ResponseEntity<Employe> trouverParId(@PathVariable Long id) {
        return service.findById(id)
                .map(ResponseEntity::ok)
                .orElseThrow(() -> new EmploiNotFoundException("Non trouvé : " + id));
    }

    @PostMapping
    public ResponseEntity<Employe> creer(@Valid @RequestBody EmployeDTO dto) {
        Employe e = service.create(dto);
        return ResponseEntity.status(HttpStatus.CREATED).body(e);
    }
}
⚙️ Service
public interface EmployeService {
List<Employe> findAll();
Optional<Employe> findById(Long id);
Employe create(EmployeDTO dto);
}
🚨 Gestion des erreurs (404)
@RestControllerAdvice
public class GlobalExceptionHandler {

    @ExceptionHandler(EmploiNotFoundException.class)
    public ResponseEntity<String> handleNotFound(EmploiNotFoundException e) {
        return ResponseEntity.status(HttpStatus.NOT_FOUND).body(e.getMessage());
    }
}
🧪 Tests MockMvc
@WebMvcTest(EmployeController.class)
class EmployeControllerTest {

    @Autowired
    MockMvc mockMvc;

    @MockBean
    EmployeService service;

    @Test
    void listerTous() throws Exception {
        when(service.findAll()).thenReturn(List.of(
                new Employe("Salah", "IT", 3500),
                new Employe("Eya", "RH", 2800)
        ));

        mockMvc.perform(get("/api/employes"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.length()").value(2));
    }

    @Test
    void getById_notFound() throws Exception {
        when(service.findById(99L))
                .thenThrow(new EmploiNotFoundException("Non trouvé"));

        mockMvc.perform(get("/api/employes/99"))
                .andExpect(status().isNotFound());
    }

    @Test
    void create_invalidBody() throws Exception {
        mockMvc.perform(post("/api/employes")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("{\"nom\":\"\",\"salaire\":-10}"))
                .andExpect(status().isBadRequest());

        verify(service, never()).create(any());
    }
}
🗄️ Base de données H2

Configuration application.properties :

spring.datasource.url=jdbc:h2:mem:testdb
spring.datasource.driverClassName=org.h2.Driver
spring.datasource.username=sa
spring.datasource.password=

spring.h2.console.enabled=true
spring.jpa.hibernate.ddl-auto=update
🚀 Lancer le projet
mvn clean install
mvn spring-boot:run
🧪 Lancer les tests
mvn test
⚠️ Problèmes fréquents
❌ MockBean introuvable

✔ Solution :

Utiliser :
<dependency>
<groupId>org.springframework.boot</groupId>
<artifactId>spring-boot-starter-test</artifactId>
<scope>test</scope>
</dependency>
❌ Validation 400 dans MockMvc

✔ C’est normal si :

nom = null ou ""
salaire <= 0
📌 Résumé

Ce projet permet de :

Tester une API REST sans serveur réel
Simuler les services avec Mockito
Vérifier les réponses HTTP
Valider les DTO automatiquement
Gérer les erreurs proprement