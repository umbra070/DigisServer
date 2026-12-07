package org.digis.business.dto.user;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.experimental.SuperBuilder;

/**
 * Базовый DTO пользователя для REST API.
 * <p>
 * Содержит общие поля, которые есть у всех представлений пользователя.
 * Бинарные атрибуты AD в наследниках представляются строками.
 */
@Data
@SuperBuilder
@NoArgsConstructor
@AllArgsConstructor
public abstract class UserDto {
    private String distinguishedName;
}
