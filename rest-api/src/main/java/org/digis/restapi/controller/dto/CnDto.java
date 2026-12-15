package org.digis.restapi.controller.dto;

import jakarta.validation.constraints.NotBlank;

public record CnDto(@NotBlank String cn) {
}
