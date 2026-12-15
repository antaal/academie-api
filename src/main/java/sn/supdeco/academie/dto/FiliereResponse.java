package sn.supdeco.academie.dto;

import sn.supdeco.academie.entity.Filiere;

public record FiliereResponse(Long id, String code, String libelle) {
    public static FiliereResponse from(Filiere f) {
        return new FiliereResponse(f.getId(), f.getCode(), f.getLibelle());
    }
}