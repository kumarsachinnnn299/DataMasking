package com.datamask.datamask_library.core;

import com.datamask.datamask_library.config.MaskingProperties;
import com.fasterxml.jackson.databind.BeanDescription;
import com.fasterxml.jackson.databind.SerializationConfig;
import com.fasterxml.jackson.databind.ser.BeanPropertyWriter;
import com.fasterxml.jackson.databind.ser.BeanSerializerModifier;

import java.util.List;

public class MaskingSerializerModifier extends BeanSerializerModifier {

    private final MaskingProperties properties;

    public MaskingSerializerModifier(MaskingProperties properties) {
        this.properties = properties;
    }

    @Override
    public List<BeanPropertyWriter> changeProperties(SerializationConfig config,
                                                     BeanDescription beanDesc,
                                                     List<BeanPropertyWriter> beanProperties) {

        for (BeanPropertyWriter writer : beanProperties) {
            String fieldName = writer.getName();

            // If the field is a String and we have a rule for it in application.yml
            if (writer.getType().getRawClass() == String.class && properties.getRules().containsKey(fieldName)) {
                writer.assignSerializer(new MaskingJsonSerializer(properties.getRules().get(fieldName)));
            }
        }
        return beanProperties;
    }
}
