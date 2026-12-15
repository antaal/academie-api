package sn.supdeco.academie.repository;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.EntityGraph;
import org.springframework.data.jpa.repository.JpaRepository;
import sn.supdeco.academie.entity.Etudiant;

import java.util.Optional;

public interface EtudiantRepository extends JpaRepository<Etudiant, Long> {

    Optional<Etudiant> findByMatricule(String matricule);

    boolean existsByMatricule(String matricule);

    boolean existsByEmail(String email);

    @EntityGraph(attributePaths = "filiere")
    Page<Etudiant> findAll(Pageable pageable);

    @EntityGraph(attributePaths = "filiere")
    Page<Etudiant> findByFiliereCode(String code, Pageable pageable);
}