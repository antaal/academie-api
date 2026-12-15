package sn.supdeco.academie.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

public record FiliereRequest(
        @NotBlank @Size(max = 20) String code,
        @NotBlank @Size(max = 150) String libelle) {
}