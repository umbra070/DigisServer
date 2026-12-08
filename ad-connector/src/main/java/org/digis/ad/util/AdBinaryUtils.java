package org.digis.ad.util;

import java.util.Base64;
import java.util.Locale;
import java.util.Objects;

/**
 * Преобразование бинарных атрибутов Active Directory в строковое
 * представление.
 * <p>
 * {@code objectGUID} и другие GUID-атрибуты возвращаются в каноническом
 * формате GUID, {@code objectSid} — в формате {@code S-1-5-...}, остальные
 * бинарные значения кодируются в Base64.
 */
public final class AdBinaryUtils {

    private AdBinaryUtils() {
    }

    /**
     * Преобразует значение бинарного атрибута AD в человекочитаемую строку.
     * <p>
     * GUID-атрибуты ({@code objectGUID}, {@code msExchArchiveGUID},
     * {@code msExchMailboxGuid}) возвращаются в каноническом формате GUID,
     * {@code objectSid} — в формате {@code S-1-5-...}, остальные значения
     * кодируются в Base64.
     *
     * @param attributeName имя атрибута AD (регистр не важен)
     * @param value         исходное бинарное значение
     * @return строковое представление атрибута
     * @throws IllegalArgumentException если GUID или SID имеет некорректный формат
     */
    public static String toText(String attributeName, byte[] value) {
        Objects.requireNonNull(value, "value must not be null");
        String name = attributeName == null ? "" : attributeName.toLowerCase(Locale.ROOT);

        return switch (name) {
            case "objectguid", "msexcharchiveguid", "msexchmailboxguid" ->
                    ObjectGuidUtils.toGuidString(value);
            case "objectsid" -> toSidString(value);
            default -> Base64.getEncoder().encodeToString(value);
        };
    }

    /**
     * Преобразует бинарный SID в строку вида {@code S-1-5-21-...}.
     */
    public static String toSidString(byte[] value) {
        Objects.requireNonNull(value, "value must not be null");
        if (value.length < 8) {
            throw new IllegalArgumentException(
                    "SID must be at least 8 bytes, but was " + value.length);
        }

        int revision = value[0] & 0xFF;
        int subAuthorityCount = value[1] & 0xFF;
        int expectedLength = 8 + subAuthorityCount * 4;
        if (value.length < expectedLength) {
            throw new IllegalArgumentException("SID is truncated: expected at least "
                    + expectedLength + " bytes, but was " + value.length);
        }

        long authority = 0;
        for (int i = 2; i < 8; i++) {
            authority = (authority << 8) | (value[i] & 0xFFL);
        }

        StringBuilder result = new StringBuilder("S-").append(revision).append('-').append(authority);
        for (int i = 0; i < subAuthorityCount; i++) {
            int offset = 8 + i * 4;
            long subAuthority = (value[offset] & 0xFFL)
                    | ((value[offset + 1] & 0xFFL) << 8)
                    | ((value[offset + 2] & 0xFFL) << 16)
                    | ((value[offset + 3] & 0xFFL) << 24);
            result.append('-').append(subAuthority);
        }
        return result.toString();
    }
}
