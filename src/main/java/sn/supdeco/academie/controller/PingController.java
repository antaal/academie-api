package sn.supdeco.academie.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import sn.supdeco.academie.config.AcademieProperties;
import sn.supdeco.academie.config.Notificateur;

@RestController
@RequestMapping("/api/ping")
public class PingController {

    private final AcademieProperties props;
    private final Notificateur notificateur;

    public PingController(AcademieProperties props, Notificateur notificateur) {
        this.props = props;
        this.notificateur = notificateur;
    }

    @GetMapping
    public PingResponse ping() {
        notificateur.envoyer("admin@supdeco.sn", "Ping reçu");
        return new PingResponse(props.nom(), props.anneeUniversitaire(), "OK");
    }

    public record PingResponse(String application, String anneeUniversitaire,
                               String statut) {
    }
}