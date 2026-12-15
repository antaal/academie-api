package sn.supdeco.academie.service;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import sn.supdeco.academie.dto.EtudiantRequest;
import sn.supdeco.academie.dto.EtudiantResponse;
import sn.supdeco.academie.entity.Etudiant;
import sn.supdeco.academie.entity.Filiere;
import sn.supdeco.academie.exception.ConflictException;
import sn.supdeco.academie.exception.ResourceNotFoundException;
import sn.supdeco.academie.repository.EtudiantRepository;
import sn.supdeco.academie.repository.FiliereRepository;

@Service
public class EtudiantService {

    private final EtudiantRepository etudiants;
    private final FiliereRepository filieres;

    public EtudiantService(EtudiantRepository etudiants, FiliereRepository filieres) {
        this.etudiants = etudiants;
        this.filieres = filieres;
    }

    public Page<EtudiantResponse> lister(String filiereCode, Pageable pageable) {
        Page<Etudiant> page = (filiereCode == null)
                ? etudiants.findAll(pageable)
                : etudiants.findByFiliereCode(filiereCode, pageable);
        return page.map(EtudiantResponse::from);
    }

    public EtudiantResponse trouver(Long id) {
        return EtudiantResponse.from(charger(id));
    }

    public EtudiantResponse creer(EtudiantRequest req) {
        if (etudiants.existsByMatricule(req.matricule())) {
            throw new ConflictException("Matricule déjà utilisé : " + req.matricule());
        }
        Filiere filiere = filieres.findById(req.filiereId())
                .orElseThrow(() -> new ResourceNotFoundException("Filière", req.filiereId()));
        Etudiant e = new Etudiant();
        e.setMatricule(req.matricule());
        e.setNom(req.nom());
        e.setPrenom(req.prenom());
        e.setEmail(req.email());
        e.setDateNaissance(req.dateNaissance());
        e.setFiliere(filiere);
        return EtudiantResponse.from(etudiants.save(e));
    }

    private Etudiant charger(Long id) {
        return etudiants.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Étudiant", id));
    }
}