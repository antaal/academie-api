package sn.supdeco.academie.service;

import org.springframework.stereotype.Service;
import sn.supdeco.academie.dto.CoursRequest;
import sn.supdeco.academie.dto.CoursResponse;
import sn.supdeco.academie.entity.Cours;
import sn.supdeco.academie.exception.ConflictException;
import sn.supdeco.academie.exception.ResourceNotFoundException;
import sn.supdeco.academie.repository.CoursRepository;

@Service
public class CoursService {

    private final CoursRepository repository;

    public CoursService(CoursRepository repository) {
        this.repository = repository;
    }

    public java.util.List<CoursResponse> lister() {
        return repository.findAll().stream().map(CoursResponse::from).toList();
    }

    public CoursResponse trouver(Long id) {
        return CoursResponse.from(charger(id));
    }

    public CoursResponse creer(CoursRequest req) {
        if (repository.existsByCode(req.code())) {
            throw new ConflictException("Le code de cours existe déjà : " + req.code());
        }
        Cours cours = new Cours();
        appliquer(cours, req);
        return CoursResponse.from(repository.save(cours));
    }

    public CoursResponse modifier(Long id, CoursRequest req) {
        Cours cours = charger(id);
        appliquer(cours, req);
        return CoursResponse.from(repository.save(cours));
    }

    public void supprimer(Long id) {
        charger(id);
        repository.deleteById(id);
    }

    private Cours charger(Long id) {
        return repository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Cours", id));
    }

    private void appliquer(Cours cours, CoursRequest req) {
        cours.setCode(req.code());
        cours.setIntitule(req.intitule());
        cours.setCredits(req.credits());
    }
}