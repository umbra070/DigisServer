package org.digis.ad.util;

import java.util.Objects;

/**
 * Преобразования SID для работы с Active Directory.
 * <p>
 * Обратные к {@link AdBinaryUtils#toSidString(byte[])}: парсинг строки
 * {@code S-1-5-...} в бинарный SID и упаковка байтов в escaped-значение
 * для LDAP-фильтра.
 */
public final class SidUtils {

    private SidUtils() {
    }

    /**
     * Байты SID → escaped-значение для LDAP-фильтра: каждый байт как {@code \XX}.
     * <p>
     * SID, в отличие от GUID, не переставляет байты — порядок «как есть».
     */
    public static String toLdapFilterValue(byte[] sid) {
        Objects.requireNonNull(sid, "sid must not be null");
        StringBuilder sb = new StringBuilder(sid.length * 3);
        for (byte b : sid) {
            sb.append('\\');
            sb.append(Character.forDigit((b >> 4) & 0xF, 16));
            sb.append(Character.forDigit(b & 0xF, 16));
        }
        return sb.toString();
    }

    /**
     * Строка SID → escaped-значение для LDAP-фильтра.
     *
     * @param sid SID в формате {@code S-1-5-...}
     * @return escaped-последовательность байт для фильтра
     * @throws IllegalArgumentException если строка не является корректным SID
     */
    public static String toLdapFilterValue(String sid) {
        return toLdapFilterValue(parse(sid));
    }

    /**
     * Строка {@code S-1-5-21-...} → бинарный SID.
     * <p>
     * Формат: {@code revision(1) | subauth_count(1) | authority(6 BE) | subauth × N (4 LE)}.
     *
     * @param sddlSid SID в формате {@code S-1-5-...}
     * @return байты SID в формате Active Directory
     * @throws IllegalArgumentException если строка не является корректным SID
     */
    public static byte[] parse(String sddlSid) {
        Objects.requireNonNull(sddlSid, "sddlSid must not be null");
        if (!sddlSid.startsWith("S-")) {
            throw new IllegalArgumentException("SID must start with 'S-': " + sddlSid);
        }
        String[] parts = sddlSid.split("-");
        if (parts.length < 3) {
            throw new IllegalArgumentException("SID has too few parts: " + sddlSid);
        }

        int revision = Integer.parseInt(parts[1]);
        long authority = Long.parseLong(parts[2]);
        int subAuthorityCount = parts.length - 3;

        byte[] result = new byte[8 + subAuthorityCount * 4];
        result[0] = (byte) revision;
        result[1] = (byte) subAuthorityCount;

        // authority — 6 байт big-endian
        for (int i = 0; i < 6; i++) {
            result[2 + i] = (byte) ((authority >> (8 * (5 - i))) & 0xFF);
        }

        // subauth — 4 байта little-endian
        for (int i = 0; i < subAuthorityCount; i++) {
            long sub = Long.parseLong(parts[3 + i]);
            int offset = 8 + i * 4;
            result[offset]     = (byte) (sub & 0xFF);
            result[offset + 1] = (byte) ((sub >> 8) & 0xFF);
            result[offset + 2] = (byte) ((sub >> 16) & 0xFF);
            result[offset + 3] = (byte) ((sub >> 24) & 0xFF);
        }
        return result;
    }
}