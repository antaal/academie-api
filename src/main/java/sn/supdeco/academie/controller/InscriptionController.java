package sn.supdeco.academie.controller;

import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;
import sn.supdeco.academie.dto.InscriptionRequest;
import sn.supdeco.academie.dto.InscriptionResponse;
import sn.supdeco.academie.dto.NoteRequest;
import sn.supdeco.academie.service.InscriptionService;

@RestController
@RequestMapping("/api/inscriptions")
public class InscriptionController {

    private final InscriptionService service;

    public InscriptionController(InscriptionService service) {
        this.service = service;
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public InscriptionResponse inscrire(@Valid @RequestBody InscriptionRequest req) {
        return service.inscrire(req);
    }

    @PatchMapping("/{id}/note")
    public InscriptionResponse saisirNote(@PathVariable Long id, @Valid @RequestBody NoteRequest req) {
        return service.saisirNote(id, req);
    }
}