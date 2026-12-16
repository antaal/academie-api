package sn.supdeco.academie.controller;

import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import sn.supdeco.academie.dto.ReleveResponse;
import sn.supdeco.academie.service.ReleveService;

@RestController
@RequestMapping("/api/me")
public class MeController {

    private final ReleveService releveService;

    public MeController(ReleveService releveService) {
        this.releveService = releveService;
    }

    // L'étudiant ne peut voir que SON relevé : identité prise dans le jeton, jamais dans l'URL
    @GetMapping("/releve")
    public ReleveResponse monReleve(Authentication authentication) {
        return releveService.pourMatricule(authentication.getName());
    }
}