package org.digis.business.dto.computer;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.experimental.SuperBuilder;

/**
 * Базовый DTO компьютера для REST API.
 * <p>
 * Содержит общие поля, которые есть у всех представлений компьютера.
 */
@Data
@SuperBuilder
@NoArgsConstructor
@AllArgsConstructor
public abstract class ComputerDto {
    private String distinguishedName;
}
