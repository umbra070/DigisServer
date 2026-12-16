package org.digis.business.mapper;

import org.digis.ad.model.AdComputer;
import org.digis.ad.util.AdBinaryUtils;
import org.digis.business.dto.computer.ComputerDto;
import org.digis.persistence.entity.ComputerEntity;
import org.springframework.beans.BeanUtils;
import org.springframework.beans.BeanWrapperImpl;

import java.time.Instant;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.function.Supplier;

/**
 * Преобразование модели AD-компьютера и JPA-сущности в DTO REST API.
 * <p>
 * Бинарные атрибуты в AD/БД хранятся как {@code byte[]}, а в DTO — в
 * человекочитаемом виде (GUID, SID или Base64).
 */
public final class ComputerMapper {
    private static final String DISTINGUISHED_NAME = "distinguishedName";

    /** Имя Java-свойства → имя атрибута AD для выбора формата строкового представления. */
    private static final Map<String, String> BINARY_ATTRIBUTES = new LinkedHashMap<>();

    static {
        BINARY_ATTRIBUTES.put("objectGUID", "objectGUID");
        BINARY_ATTRIBUTES.put("objectSid", "objectSid");
    }

    private static final String[] BINARY_PROPERTIES =
            BINARY_ATTRIBUTES.keySet().toArray(new String[0]);

    private ComputerMapper() {
    }

    /**
     * Преобразует компьютер AD в JPA-сущность для сохранения в локальной БД.
     *
     * @param source компьютер AD
     * @return сущность компьютера или {@code null}, если источник равен {@code null}
     */
    public static ComputerEntity toEntity(AdComputer source) {
        if (source == null) {
            return null;
        }
        ComputerEntity target = new ComputerEntity();
        BeanUtils.copyProperties(source, target, DISTINGUISHED_NAME);
        if (source.getDistinguishedName() != null) {
            target.setDistinguishedName(source.getDistinguishedName().toString());
        }
        target.setIsDeleted(Boolean.TRUE.equals(source.getIsDeleted()));
        target.setSyncedAt(Instant.now());
        return target;
    }

    /**
     * Преобразует компьютер AD в DTO REST API.
     *
     * @param source  компьютер AD
     * @param factory фабрика конкретного DTO
     * @param <T>     тип создаваемого DTO
     * @return DTO компьютера или {@code null}, если источник равен {@code null}
     */
    public static <T extends ComputerDto> ComputerDto toComputerDto(AdComputer source, Supplier<T> factory) {
        if (source == null) {
            return null;
        }
        ComputerDto target = factory.get();
        BeanUtils.copyProperties(source, target, ignoredForAdSource());
        if (source.getDistinguishedName() != null) {
            target.setDistinguishedName(source.getDistinguishedName().toString());
        }
        copyBinaryAsText(source, target);
        return target;
    }

    /**
     * Преобразует JPA-сущность компьютера в DTO REST API.
     *
     * @param source  сущность компьютера из локальной БД
     * @param factory фабрика конкретного DTO
     * @param <T>     тип создаваемого DTO
     * @return DTO компьютера или {@code null}, если источник равен {@code null}
     */
    public static <T extends ComputerDto> ComputerDto toComputerDto(ComputerEntity source, Supplier<T> factory) {
        if (source == null) {
            return null;
        }
        ComputerDto target = factory.get();
        BeanUtils.copyProperties(source, target, BINARY_PROPERTIES);
        copyBinaryAsText(source, target);
        return target;
    }

    private static String[] ignoredForAdSource() {
        String[] ignored = new String[BINARY_PROPERTIES.length + 1];
        ignored[0] = DISTINGUISHED_NAME;
        System.arraycopy(BINARY_PROPERTIES, 0, ignored, 1, BINARY_PROPERTIES.length);
        return ignored;
    }

    /**
     * Копирует бинарные поля источника в целевой DTO, преобразуя их в
     * человекочитаемые строки.
     */
    private static void copyBinaryAsText(Object source, Object target) {
        BeanWrapperImpl sourceWrapper = new BeanWrapperImpl(source);
        BeanWrapperImpl targetWrapper = new BeanWrapperImpl(target);

        BINARY_ATTRIBUTES.forEach((property, attributeName) -> {
            Object value = sourceWrapper.getPropertyValue(property);
            if (value instanceof byte[] bytes) {
                targetWrapper.setPropertyValue(property, AdBinaryUtils.toText(attributeName, bytes));
            }
        });
    }
}
