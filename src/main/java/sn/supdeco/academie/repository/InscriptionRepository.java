package sn.supdeco.academie.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import sn.supdeco.academie.entity.Inscription;
import java.util.List;

public interface InscriptionRepository extends JpaRepository<Inscription, Long> {

    boolean existsByEtudiantIdAndCoursIdAndAnneeUniversitaire(
            Long etudiantId, Long coursId, String anneeUniversitaire);

    List<Inscription> findByEtudiantIdOrderByAnneeUniversitaireDesc(Long etudiantId);


}