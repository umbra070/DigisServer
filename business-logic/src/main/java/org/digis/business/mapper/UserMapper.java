package org.digis.business.mapper;

import org.digis.ad.model.AdUser;
import org.digis.ad.util.AdBinaryUtils;
import org.digis.business.dto.user.UserDto;
import org.digis.persistence.entity.UserEntity;
import org.springframework.beans.BeanUtils;
import org.springframework.beans.BeanWrapperImpl;

import java.time.Instant;
import java.util.LinkedHashMap;
import java.util.Locale;
import java.util.Map;
import java.util.function.Supplier;

/**
 * Преобразование модели AD и JPA-сущности в DTO REST API.
 * <p>
 * Бинарные атрибуты в AD/БД хранятся как {@code byte[]}, а в DTO — в
 * человекочитаемом виде (GUID, SID или Base64).
 */
public final class UserMapper {

    private static final String DISTINGUISHED_NAME = "distinguishedName";

    /** Имя Java-свойства → имя атрибута AD для выбора формата строкового представления. */
    private static final Map<String, String> BINARY_ATTRIBUTES = new LinkedHashMap<>();

    static {
        BINARY_ATTRIBUTES.put("objectGuid", "objectGUID");
        BINARY_ATTRIBUTES.put("objectSid", "objectSid");
        BINARY_ATTRIBUTES.put("msExchArchiveGUID", "msExchArchiveGUID");
        BINARY_ATTRIBUTES.put("msExchMailboxGuid", "msExchMailboxGuid");
        BINARY_ATTRIBUTES.put("msExchBlockedSendersHash", "msExchBlockedSendersHash");
        BINARY_ATTRIBUTES.put("msExchSafeRecipientsHash", "msExchSafeRecipientsHash");
        BINARY_ATTRIBUTES.put("msExchSafeSenderHash", "msExchSafeSenderHash");
        BINARY_ATTRIBUTES.put("msExchSafeSendersHash", "msExchSafeSendersHash");
    }

    private static final String[] BINARY_PROPERTIES =
            BINARY_ATTRIBUTES.keySet().toArray(new String[0]);

    private UserMapper() {
    }

    /**
     * Преобразует пользователя AD в JPA-сущность для сохранения в локальной БД.
     * <p>
     * Дополнительно приводит почту к нижнему регистру, выставляет признак
     * удаления и время синхронизации.
     *
     * @param source пользователь AD
     * @return сущность пользователя или {@code null}, если источник равен {@code null}
     */
    public static UserEntity toEntity(AdUser source) {
        if (source == null) {
            return null;
        }
        UserEntity target = new UserEntity();
        BeanUtils.copyProperties(source, target, DISTINGUISHED_NAME);
        if (source.getDistinguishedName() != null) {
            target.setDistinguishedName(source.getDistinguishedName().toString());
        }
        target.setIsDeleted(Boolean.TRUE.equals(source.getIsDeleted()));
        target.setSyncedAt(Instant.now());
        if (source.getMail() != null) {
            target.setMail(source.getMail().toLowerCase(Locale.ROOT));
        }

        return target;
    }

    /**
     * Преобразует пользователя AD в DTO REST API.
     *
     * @param source  пользователь AD
     * @param factory фабрика конкретного DTO; должна создавать DTO со
     *                строковыми полями для всех бинарных атрибутов
     * @param <T>     тип создаваемого DTO
     * @return DTO пользователя или {@code null}, если источник равен {@code null}
     */
    public static <T extends UserDto> UserDto toUserDto(AdUser source, Supplier<T> factory) {
        if (source == null) {
            return null;
        }

        UserDto target = factory.get();
        BeanUtils.copyProperties(source, target, ignoredForAdSource());

        if (source.getDistinguishedName() != null) {
            target.setDistinguishedName(source.getDistinguishedName().toString());
        }
        copyBinaryAsText(source, target);

        return target;
    }

    /**
     * Преобразует JPA-сущность пользователя в DTO REST API.
     *
     * @param source  сущность пользователя из локальной БД
     * @param factory фабрика конкретного DTO; должна создавать DTO со
     *                строковыми полями для всех бинарных атрибутов
     * @param <T>     тип создаваемого DTO
     * @return DTO пользователя или {@code null}, если источник равен {@code null}
     */
    public static <T extends UserDto> UserDto toUserDto(UserEntity source, Supplier<T> factory) {
        if (source == null) {
            return null;
        }

        UserDto target = factory.get();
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
