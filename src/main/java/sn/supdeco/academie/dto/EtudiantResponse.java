package sn.supdeco.academie.dto;

import sn.supdeco.academie.entity.Etudiant;

public record EtudiantResponse(Long id, String matricule, String nom, String prenom,
                               String email, String filiereCode) {
    public static EtudiantResponse from(Etudiant e) {
        return new EtudiantResponse(e.getId(), e.getMatricule(), e.getNom(), e.getPrenom(),
                e.getEmail(), e.getFiliere().getCode());
    }
}