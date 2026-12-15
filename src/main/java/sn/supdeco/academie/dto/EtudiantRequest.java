package sn.supdeco.academie.dto;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

import java.time.LocalDate;

public record EtudiantRequest(
        @NotBlank String matricule,
        @NotBlank String nom,
        @NotBlank String prenom,
        @NotBlank @Email String email,
        LocalDate dateNaissance,
        @NotNull Long filiereId) {
}