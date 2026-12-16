package org.digis.restapi.controller.dto;

import jakarta.validation.constraints.NotBlank;

/**
 * Тело запроса поиска пользователя по добавочному номеру телефона.
 *
 * @param phoneNumber добавочный номер
 */
public record ExtensionPhoneNumberDto(@NotBlank String phoneNumber) {
}
