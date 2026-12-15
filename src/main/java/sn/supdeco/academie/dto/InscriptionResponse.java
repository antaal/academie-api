package sn.supdeco.academie.dto;

import sn.supdeco.academie.entity.Inscription;
import java.math.BigDecimal;

public record InscriptionResponse(Long id, Long etudiantId, String coursCode,
                                  String anneeUniversitaire, BigDecimal note) {
    public static InscriptionResponse from(Inscription i) {
        return new InscriptionResponse(i.getId(), i.getEtudiant().getId(),
                i.getCours().getCode(), i.getAnneeUniversitaire(), i.getNote());
    }
}