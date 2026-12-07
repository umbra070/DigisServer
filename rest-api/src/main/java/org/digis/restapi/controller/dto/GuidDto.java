package org.digis.restapi.controller.dto;

import jakarta.validation.constraints.NotBlank;

/**
 * Тело запроса поиска пользователя по {@code objectGUID}.
 *
 * @param objectGuid GUID в формате {@code xxxxxxxx-xxxx-xxxx-xxxx-xxxxxxxxxxxx}
 */
public record GuidDto(@NotBlank String objectGuid) {
}
