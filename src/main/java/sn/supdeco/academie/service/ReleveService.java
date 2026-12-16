package sn.supdeco.academie.service;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import sn.supdeco.academie.dto.ReleveResponse;
import sn.supdeco.academie.entity.Etudiant;
import sn.supdeco.academie.entity.Inscription;
import sn.supdeco.academie.exception.ResourceNotFoundException;
import sn.supdeco.academie.repository.EtudiantRepository;
import sn.supdeco.academie.repository.InscriptionRepository;
import sn.supdeco.academie.util.CalculMoyenne;

import java.util.List;

@Service
@Transactional(readOnly = true)
public class ReleveService {

    private final EtudiantRepository etudiants;
    private final InscriptionRepository inscriptions;

    public ReleveService(EtudiantRepository etudiants, InscriptionRepository inscriptions) {
        this.etudiants = etudiants;
        this.inscriptions = inscriptions;
    }

    public ReleveResponse pourMatricule(String matricule) {
        Etudiant etudiant = etudiants.findByMatricule(matricule).orElseThrow(
                () -> new ResourceNotFoundException("Étudiant", matricule));

        List<Inscription> liste =
                inscriptions.findByEtudiantIdOrderByAnneeUniversitaireDesc(etudiant.getId());

        List<ReleveResponse.LigneReleve> lignes = liste.stream()
                .map(i -> new ReleveResponse.LigneReleve(
                        i.getCours().getCode(),
                        i.getCours().getIntitule(),
                        i.getCours().getCredits(),
                        i.getAnneeUniversitaire(),
                        i.getNote()))
                .toList();

        var moyenne = CalculMoyenne.ponderee(liste).orElse(null);

        return new ReleveResponse(
                etudiant.getMatricule(),
                etudiant.getNom(),
                etudiant.getPrenom(),
                lignes,
                moyenne);
    }
}