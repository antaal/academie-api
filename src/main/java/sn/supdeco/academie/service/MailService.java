package sn.supdeco.academie.service;

import org.springframework.mail.SimpleMailMessage;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.stereotype.Service;
import sn.supdeco.academie.entity.Cours;
import sn.supdeco.academie.entity.Etudiant;

@Service
public class MailService {

    private final JavaMailSender mailSender;

    public MailService(JavaMailSender mailSender) {
        this.mailSender = mailSender;
    }

    public void envoyerConfirmationInscription(Etudiant etudiant, Cours cours, String anneeUniversitaire) {
        SimpleMailMessage message = new SimpleMailMessage();
        message.setTo(etudiant.getEmail());
        message.setFrom("no-reply@supdeco-academie.sn");
        message.setSubject("Confirmation d'inscription - " + cours.getIntitule());
        message.setText(
                "Bonjour " + etudiant.getPrenom() + " " + etudiant.getNom() + ",\n\n" +
                        "Votre inscription au cours " + cours.getCode() + " - " + cours.getIntitule() +
                        " pour l'annee universitaire " + anneeUniversitaire + " a bien ete enregistree.\n\n" +
                        "Cordialement,\nSupdeco Academie"
        );
        mailSender.send(message);
    }
}