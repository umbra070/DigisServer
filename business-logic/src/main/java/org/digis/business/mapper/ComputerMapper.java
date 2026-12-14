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

public class ComputerMapper {
    private static final String DISTINGUISHED_NAME = "distinguishedName";
    private static final Map<String, String> BINARY_ATTRIBUTES = new LinkedHashMap<>();
    static {
        BINARY_ATTRIBUTES.put("objectGuid", "objectGUID");
        BINARY_ATTRIBUTES.put("objectSid", "objectSid");
    }
    private static final String[] BINARY_PROPERTIES =
            BINARY_ATTRIBUTES.keySet().toArray(new String[0]);

    public static ComputerEntity toEntity(AdComputer source){
        if(source == null){
            return null;
        }
        ComputerEntity target = new ComputerEntity();
        BeanUtils.copyProperties(source, target, DISTINGUISHED_NAME);
        if(source.getDistinguishedName() != null){
            target.setDistinguishedName(source.getDistinguishedName().toString());
        }
        target.setSyncedAt(Instant.now());
        return target;
    }

    public static <T extends ComputerDto> ComputerDto toComputerDto(AdComputer source, Supplier<T> factory){
        if(source == null){
            return null;
        }
        ComputerDto target = factory.get();
        BeanUtils.copyProperties(source, target, ignoredForAdSource());
        copyBinaryAsText(source, target);
        return target;
    }

    public static <T extends ComputerDto> ComputerDto toComputerDto(ComputerEntity source, Supplier<T> factory){
        if(source == null){
            return null;
        }
        ComputerDto target = factory.get();
        BeanUtils.copyProperties(source, target);
        copyBinaryAsText(source, target);
        return target;
    }


    private static String[] ignoredForAdSource() {
        String[] ignored = new String[BINARY_PROPERTIES.length + 1];
        ignored[0] = DISTINGUISHED_NAME;
        System.arraycopy(BINARY_PROPERTIES, 0, ignored, 1, BINARY_PROPERTIES.length);
        return ignored;
    }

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
