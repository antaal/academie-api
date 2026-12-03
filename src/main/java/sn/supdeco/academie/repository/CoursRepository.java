package sn.supdeco.academie.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import sn.supdeco.academie.entity.Cours;

public interface CoursRepository extends JpaRepository<Cours, Long> {

    boolean existsByCode(String code);
}