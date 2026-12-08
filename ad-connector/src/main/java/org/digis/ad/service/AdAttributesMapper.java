package org.digis.ad.service;

import org.digis.ad.util.AdBinaryUtils;
import org.springframework.ldap.core.AttributesMapper;
import org.springframework.ldap.odm.annotations.Attribute;
import org.springframework.ldap.odm.annotations.Id;
import org.springframework.ldap.support.LdapUtils;

import javax.naming.Name;
import javax.naming.NamingEnumeration;
import javax.naming.NamingException;
import javax.naming.directory.Attributes;
import java.lang.reflect.Field;
import java.util.ArrayList;
import java.util.Base64;
import java.util.HashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;

/**
 * Универсальный {@link AttributesMapper} для моделей Active Directory.
 * <p>
 * Заполняет поля модели по ODM-аннотациям {@link Attribute} и {@link Id},
 * поэтому отдельные мапперы для каждой сущности не требуются. Поддерживаются
 * строковые, числовые, логические, бинарные и многозначные
 * ({@code List<String>}) атрибуты.
 * <p>
 * Бинарные значения копируются в поля {@code byte[]} без преобразования. Если
 * бинарный атрибут объявлен строковым полем, он преобразуется в GUID, SID или
 * Base64 через {@link AdBinaryUtils}.
 *
 * @param <T> тип модели Active Directory
 */
public class AdAttributesMapper<T> implements AttributesMapper<T> {

    private final Class<T> type;

    public AdAttributesMapper(Class<T> type) {
        this.type = type;
    }

    @Override
    public T mapFromAttributes(Attributes attributes) throws NamingException {
        Map<String, javax.naming.directory.Attribute> attributeMap = indexAttributes(attributes);
        try {
            T target = type.getDeclaredConstructor().newInstance();
            for (Field field : type.getDeclaredFields()) {
                field.setAccessible(true);
                if (field.isAnnotationPresent(Id.class)) {
                    field.set(target, resolveDistinguishedName(attributeMap));
                    continue;
                }
                Attribute annotation = field.getAnnotation(Attribute.class);
                if (annotation == null) {
                    continue;
                }
                Object value = readAttribute(attributeMap, annotation.name(), field.getType());
                if (value != null) {
                    field.set(target, value);
                }
            }
            return target;
        } catch (ReflectiveOperationException e) {
            throw new NamingException("Cannot map LDAP attributes to " + type.getName() + ": " + e.getMessage());
        }
    }

    private Map<String, javax.naming.directory.Attribute> indexAttributes(Attributes attributes) throws NamingException {
        Map<String, javax.naming.directory.Attribute> attributeMap = new HashMap<>();
        NamingEnumeration<? extends javax.naming.directory.Attribute> enumeration = attributes.getAll();
        while (enumeration.hasMore()) {
            javax.naming.directory.Attribute attribute = enumeration.next();
            attributeMap.put(attribute.getID().toLowerCase(Locale.ROOT), attribute);
        }
        return attributeMap;
    }

    private Object readAttribute(Map<String, javax.naming.directory.Attribute> attributeMap,
                                 String name,
                                 Class<?> fieldType) throws NamingException {
        javax.naming.directory.Attribute attribute = attributeMap.get(name.toLowerCase(Locale.ROOT));
        if (attribute == null) {
            return null;
        }
        if (List.class.isAssignableFrom(fieldType)) {
            return readMultiValue(attribute);
        }
        Object value = attribute.get();
        if (value == null) {
            return null;
        }
        if (value instanceof byte[] bytes) {
            if (fieldType == byte[].class) {
                return bytes.clone();
            }
            return AdBinaryUtils.toText(name, bytes);
        }
        return convert(value, fieldType);
    }

    private List<String> readMultiValue(javax.naming.directory.Attribute attribute) throws NamingException {
        List<String> values = new ArrayList<>();
        NamingEnumeration<?> enumeration = attribute.getAll();
        while (enumeration.hasMore()) {
            Object value = enumeration.next();
            if (value != null) {
                values.add(toString(value));
            }
        }
        return values;
    }

    private Object convert(Object value, Class<?> fieldType) throws NamingException {
        if (fieldType.isInstance(value)) {
            return value;
        }
        String text = value.toString().trim();
        try {
            if (fieldType == String.class) {
                return text;
            }
            if (fieldType == Boolean.class) {
                return parseBoolean(text);
            }
            if (fieldType == Integer.class) {
                return Integer.valueOf(text);
            }
            if (fieldType == Long.class) {
                return Long.valueOf(text);
            }
            if (fieldType == Name.class) {
                return LdapUtils.newLdapName(text);
            }
        } catch (NumberFormatException e) {
            throw new NamingException("Cannot convert value '" + text + "' to " + fieldType.getSimpleName());
        }
        throw new NamingException("Unsupported attribute type: " + fieldType.getName());
    }

    private Boolean parseBoolean(String value) {
        if ("TRUE".equalsIgnoreCase(value) || "1".equals(value)) {
            return Boolean.TRUE;
        }
        if ("FALSE".equalsIgnoreCase(value) || "0".equals(value)) {
            return Boolean.FALSE;
        }
        return Boolean.valueOf(value);
    }

    private Name resolveDistinguishedName(Map<String, javax.naming.directory.Attribute> attributeMap)
            throws NamingException {
        javax.naming.directory.Attribute attribute = attributeMap.get("distinguishedname");
        if (attribute != null) {
            Object value = attribute.get();
            if (value != null && !value.toString().isBlank()) {
                return LdapUtils.newLdapName(value.toString());
            }
        }
        return LdapUtils.emptyLdapName();
    }

    private String toString(Object value) {
        if (value instanceof byte[] bytes) {
            return Base64.getEncoder().encodeToString(bytes);
        }
        return value.toString();
    }
}
