package org.digis.restapi.controller.dto;

import jakarta.validation.constraints.NotBlank;

/**
 * Тело запроса поиска компьютера по имени {@code cn}.
 *
 * @param cn имя компьютера
 */
public record CnDto(@NotBlank String cn) {
}
