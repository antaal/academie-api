package sn.supdeco.academie.service;

import org.springframework.stereotype.Service;
import sn.supdeco.academie.dto.FiliereRequest;
import sn.supdeco.academie.dto.FiliereResponse;
import sn.supdeco.academie.entity.Filiere;
import sn.supdeco.academie.exception.ConflictException;
import sn.supdeco.academie.exception.ResourceNotFoundException;
import sn.supdeco.academie.repository.FiliereRepository;

import java.util.List;

@Service
public class FiliereService {

    private final FiliereRepository repository;

    public FiliereService(FiliereRepository repository) {
        this.repository = repository;
    }

    public List<FiliereResponse> lister() {
        return repository.findAll().stream().map(FiliereResponse::from).toList();
    }

    public FiliereResponse creer(FiliereRequest req) {
        if (repository.existsByCode(req.code())) {
            throw new ConflictException("Le code de filière existe déjà : " + req.code());
        }
        Filiere f = new Filiere();
        f.setCode(req.code());
        f.setLibelle(req.libelle());
        return FiliereResponse.from(repository.save(f));
    }

    public void supprimer(Long id) {
        repository.findById(id).orElseThrow(() -> new ResourceNotFoundException("Filière", id));
        repository.deleteById(id);
    }
}