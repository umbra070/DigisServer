package org.digis.restapi.controller.dto;

import jakarta.validation.constraints.NotBlank;

/**
 * Тело запроса поиска пользователя по адресу электронной почты.
 *
 * @param mail адрес электронной почты
 */
public record MailDto(@NotBlank String mail) {
}
