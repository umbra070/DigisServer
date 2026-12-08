package org.digis.ad.util;

import java.util.Locale;
import java.util.Objects;

/**
 * Преобразование {@code objectGUID} между канонической строкой, байтами в
 * формате Active Directory и escaped-значением для LDAP-фильтра.
 */
public final class ObjectGuidUtils {

    private static final int GUID_HEX_LENGTH = 32;

    private ObjectGuidUtils() {
    }

    /**
     * Преобразует GUID в escaped-последовательность байт для фильтра
     * {@code (objectGUID=...)}.
     * <p>
     * Active Directory хранит {@code objectGUID} как 16-байтовое бинарное
     * значение, в котором первые три компонента GUID записаны в little-endian
     * порядке. Передать GUID обычной строкой через {@code @Query} нельзя:
     * Spring Data LDAP экранирует параметр как строку, а не как байты.
     *
     * @param guid GUID в формате {@code xxxxxxxx-xxxx-xxxx-xxxx-xxxxxxxxxxxx},
     *             в фигурных скобках или в виде 32 hex-символов
     * @return escaped-значение, например {@code \33\22\11\00...}
     * @throws IllegalArgumentException если строка не является корректным GUID
     */
    public static String toLdapFilterValue(String guid) {
        return escape(toActiveDirectoryBytes(guid));
    }

    /**
     * Преобразует бинарное значение {@code objectGUID} из Active Directory
     * в каноническую строку GUID.
     *
     * @param value 16 байт в порядке хранения Active Directory
     * @return GUID в формате {@code xxxxxxxx-xxxx-xxxx-xxxx-xxxxxxxxxxxx}
     * @throws IllegalArgumentException если длина значения не равна 16 байтам
     */
    public static String toGuidString(byte[] value) {
        Objects.requireNonNull(value, "value must not be null");
        if (value.length != 16) {
            throw new IllegalArgumentException(
                    "GUID must be exactly 16 bytes, but was " + value.length);
        }

        byte[] canonical = new byte[16];
        canonical[0] = value[3];
        canonical[1] = value[2];
        canonical[2] = value[1];
        canonical[3] = value[0];
        canonical[4] = value[5];
        canonical[5] = value[4];
        canonical[6] = value[7];
        canonical[7] = value[6];
        System.arraycopy(value, 8, canonical, 8, 8);

        StringBuilder result = new StringBuilder(36);
        for (int i = 0; i < canonical.length; i++) {
            if (i == 4 || i == 6 || i == 8 || i == 10) {
                result.append('-');
            }
            result.append(Character.forDigit((canonical[i] >> 4) & 0x0F, 16));
            result.append(Character.forDigit(canonical[i] & 0x0F, 16));
        }
        return result.toString();
    }

    /**
     * Преобразует каноническую строку GUID в 16 байт в формате хранения AD
     * (первые три компонента — little-endian).
     *
     * @param guid GUID в формате {@code xxxxxxxx-xxxx-xxxx-xxxx-xxxxxxxxxxxx},
     *             в фигурных скобках или в виде 32 hex-символов
     * @return 16 байт в порядке хранения Active Directory
     * @throws IllegalArgumentException если строка не является корректным GUID
     */
    public static byte[] toBytes(String guid) {
        return toActiveDirectoryBytes(guid);
    }

    static byte[] toActiveDirectoryBytes(String guid) {
        String hex = normalize(guid);
        byte[] result = new byte[16];

        // time_low (4 байта), time_mid (2 байта) и time_hi (2 байта)
        // в AD записаны в обратном порядке (little-endian).
        copyReversed(hex, 0, result, 0, 4);
        copyReversed(hex, 8, result, 4, 2);
        copyReversed(hex, 12, result, 6, 2);

        // clock_seq и node хранятся как есть.
        for (int i = 0; i < 8; i++) {
            result[8 + i] = parseByte(hex, 16 + i * 2);
        }

        return result;
    }

    private static void copyReversed(String hex, int hexOffset, byte[] target,
                                     int targetOffset, int byteCount) {
        for (int i = 0; i < byteCount; i++) {
            int position = hexOffset + (byteCount - 1 - i) * 2;
            target[targetOffset + i] = parseByte(hex, position);
        }
    }

    private static byte parseByte(String hex, int position) {
        return (byte) Integer.parseInt(hex.substring(position, position + 2), 16);
    }

    private static String normalize(String guid) {
        String value = Objects.requireNonNull(guid, "guid must not be null").trim();

        if (value.startsWith("{") && value.endsWith("}")) {
            value = value.substring(1, value.length() - 1);
        }

        value = value.replace("-", "");
        if (value.length() != GUID_HEX_LENGTH) {
            throw new IllegalArgumentException(
                    "GUID must contain exactly 32 hexadecimal digits: " + guid);
        }

        for (int i = 0; i < value.length(); i++) {
            if (Character.digit(value.charAt(i), 16) < 0) {
                throw new IllegalArgumentException(
                        "GUID contains non-hexadecimal characters: " + guid);
            }
        }

        return value.toLowerCase(Locale.ROOT);
    }

    private static String escape(byte[] bytes) {
        StringBuilder result = new StringBuilder(bytes.length * 3);
        for (byte value : bytes) {
            result.append('\\');
            result.append(Character.forDigit((value >> 4) & 0x0F, 16));
            result.append(Character.forDigit(value & 0x0F, 16));
        }
        return result.toString();
    }
}
