package org.digis.restapi.controller.dto;

import jakarta.validation.constraints.NotBlank;

/**
 * Тело запроса поиска пользователя по логину {@code sAMAccountName}.
 *
 * @param username логин пользователя
 */
public record UsernameDto(@NotBlank String username) {
}
