package org.digis.restapi.controller.dto;

import jakarta.validation.constraints.NotBlank;

/**
 * Тело запроса поиска пользователя по {@code objectSid}.
 *
 * @param objectSid SID в формате {@code S-1-5-...}
 */
public record SidDto(@NotBlank String objectSid) {
}
