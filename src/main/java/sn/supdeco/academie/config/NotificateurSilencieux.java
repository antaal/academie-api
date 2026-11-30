package sn.supdeco.academie.config;

import org.springframework.context.annotation.Profile;
import org.springframework.stereotype.Component;

@Component
@Profile("!dev")      // tous les profils sauf dev
public class NotificateurSilencieux implements Notificateur {

    @Override
    public void envoyer(String destinataire, String message) {
        // volontairement vide : un vrai envoi d'e-mail viendrait ici
    }
}