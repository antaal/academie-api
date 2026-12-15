package sn.supdeco.academie.controller;

import jakarta.validation.Valid;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;
import sn.supdeco.academie.dto.EtudiantRequest;
import sn.supdeco.academie.dto.EtudiantResponse;
import sn.supdeco.academie.dto.InscriptionResponse;
import sn.supdeco.academie.service.EtudiantService;
import sn.supdeco.academie.service.InscriptionService;

import java.util.List;

@RestController
@RequestMapping("/api/etudiants")
public class EtudiantController {

    private final EtudiantService service;
    private final InscriptionService inscriptionService;

    public EtudiantController(EtudiantService service, InscriptionService inscriptionService) {
        this.service = service;
        this.inscriptionService = inscriptionService;
    }

    @GetMapping
    public Page<EtudiantResponse> lister(
            @RequestParam(required = false) String filiere, Pageable pageable) {
        return service.lister(filiere, pageable);
    }

    @GetMapping("/{id}")
    public EtudiantResponse trouver(@PathVariable Long id) {
        return service.trouver(id);
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public EtudiantResponse creer(@Valid @RequestBody EtudiantRequest req) {
        return service.creer(req);
    }

    @GetMapping("/{id}/inscriptions")
    public List<InscriptionResponse> listerInscriptions(@PathVariable Long id) {
        return inscriptionService.listerParEtudiant(id);
    }
}