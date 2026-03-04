/** Clasa pentru gestionarea rutelor REST /api/carti si expunerea operatiilor CRUD in format JSON, pentru testare
 * @author Sultzer Roxana-Maria
 * @version 8 Ianuarie 2026
 */
package acs.upb.biblioteca_personala.controller;

import acs.upb.biblioteca_personala.model.Carte;
import acs.upb.biblioteca_personala.service.CarteService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/carti")
public class CarteRestController {

    private final CarteService service;

    public CarteRestController(CarteService service) {
        this.service = service;
    }

    @GetMapping
    public List<Carte> getAll() {
        return service.getToateCartile();
    }

    @GetMapping("/{id}")
    public ResponseEntity<Carte> getById(@PathVariable Long id) {
        return service.getCarte(id)
                .map(ResponseEntity::ok)
                .orElseGet(() -> ResponseEntity.notFound().build());
    }

    @GetMapping("/search")
    public List<Carte> search(@RequestParam(required = false) String q) {
        return service.cauta(q);
    }

    @PostMapping
    public ResponseEntity<Carte> create(@Valid @RequestBody Carte carte) {
        service.adaugaCarte(carte, null);
        return ResponseEntity.status(HttpStatus.CREATED).body(carte);
    }

    @PutMapping("/{id}")
    public ResponseEntity<Void> update(@PathVariable Long id, @Valid @RequestBody Carte carte) {
        service.updateCarte(id, carte, null);
        return ResponseEntity.ok().build();
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        service.stergeCarte(id);
        return ResponseEntity.noContent().build();
    }
}
