package sn.supdeco.academie.service;

import org.springframework.stereotype.Service;
import sn.supdeco.academie.dto.InscriptionRequest;
import sn.supdeco.academie.dto.InscriptionResponse;
import sn.supdeco.academie.dto.NoteRequest;
import sn.supdeco.academie.entity.Cours;
import sn.supdeco.academie.entity.Etudiant;
import sn.supdeco.academie.entity.Inscription;
import sn.supdeco.academie.exception.ConflictException;
import sn.supdeco.academie.exception.ResourceNotFoundException;
import sn.supdeco.academie.repository.CoursRepository;
import sn.supdeco.academie.repository.EtudiantRepository;
import sn.supdeco.academie.repository.InscriptionRepository;

import java.util.List;

@Service
public class InscriptionService {

    private final InscriptionRepository inscriptions;
    private final EtudiantRepository etudiants;
    private final CoursRepository cours;
    private final MailService mailService;

    public InscriptionService(InscriptionRepository inscriptions,
                              EtudiantRepository etudiants,
                              CoursRepository cours,
                              MailService mailService) {
        this.inscriptions = inscriptions;
        this.etudiants = etudiants;
        this.cours = cours;
        this.mailService = mailService;
    }

    public InscriptionResponse inscrire(InscriptionRequest req) {
        Etudiant etudiant = etudiants.findById(req.etudiantId())
                .orElseThrow(() -> new ResourceNotFoundException("Étudiant", req.etudiantId()));
        Cours c = cours.findById(req.coursId())
                .orElseThrow(() -> new ResourceNotFoundException("Cours", req.coursId()));

        if (inscriptions.existsByEtudiantIdAndCoursIdAndAnneeUniversitaire(
                etudiant.getId(), c.getId(), req.anneeUniversitaire())) {
            throw new ConflictException("Étudiant déjà inscrit à ce cours cette année");
        }
        Inscription saved = inscriptions.save(new Inscription(etudiant, c, req.anneeUniversitaire()));
        mailService.envoyerConfirmationInscription(etudiant, c, req.anneeUniversitaire());
        return InscriptionResponse.from(saved);
    }

    public List<InscriptionResponse> listerParEtudiant(Long etudiantId) {
        if (!etudiants.existsById(etudiantId)) {
            throw new ResourceNotFoundException("Étudiant", etudiantId);
        }
        return inscriptions.findByEtudiantIdOrderByAnneeUniversitaireDesc(etudiantId)
                .stream()
                .map(InscriptionResponse::from)
                .toList();
    }

    public InscriptionResponse saisirNote(Long id, NoteRequest req) {
        Inscription i = inscriptions.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Inscription", id));
        i.setNote(req.note());
        return InscriptionResponse.from(inscriptions.save(i));
    }
}