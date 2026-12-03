package sn.supdeco.academie.dto;

import sn.supdeco.academie.entity.Cours;

public record CoursResponse(Long id, String code, String intitule, int credits) {

    public static CoursResponse from(Cours c) {
        return new CoursResponse(c.getId(), c.getCode(), c.getIntitule(), c.getCredits());
    }
}