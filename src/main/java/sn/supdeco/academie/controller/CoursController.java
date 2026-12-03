package sn.supdeco.academie.controller;

import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.support.ServletUriComponentsBuilder;
import sn.supdeco.academie.dto.CoursRequest;
import sn.supdeco.academie.dto.CoursResponse;
import sn.supdeco.academie.service.CoursService;

import java.net.URI;
import java.util.List;

@RestController
@RequestMapping("/api/cours")
public class CoursController {

    private final CoursService service;

    public CoursController(CoursService service) {
        this.service = service;
    }

    @GetMapping
    public List<CoursResponse> lister() {
        return service.lister();
    }

    @GetMapping("/{id}")
    public CoursResponse trouver(@PathVariable Long id) {
        return service.trouver(id);
    }

    @PostMapping
    public ResponseEntity<CoursResponse> creer(@Valid @RequestBody CoursRequest req) {
        CoursResponse cree = service.creer(req);
        URI location = ServletUriComponentsBuilder.fromCurrentRequest()
                .path("/{id}").buildAndExpand(cree.id()).toUri();
        return ResponseEntity.created(location).body(cree);
    }

    @PutMapping("/{id}")
    public CoursResponse modifier(@PathVariable Long id, @Valid @RequestBody CoursRequest req) {
        return service.modifier(id, req);
    }

    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void supprimer(@PathVariable Long id) {
        service.supprimer(id);
    }
}