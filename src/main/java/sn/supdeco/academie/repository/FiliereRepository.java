package sn.supdeco.academie.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import sn.supdeco.academie.entity.Filiere;

public interface FiliereRepository extends JpaRepository<Filiere, Long> {

    boolean existsByCode(String code);
}