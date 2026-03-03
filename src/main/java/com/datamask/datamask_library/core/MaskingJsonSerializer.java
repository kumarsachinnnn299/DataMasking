package com.datamask.datamask_library.core;


import com.datamask.datamask_library.config.MaskingProperties;
import com.fasterxml.jackson.core.JsonGenerator;
import com.fasterxml.jackson.databind.JsonSerializer;
import com.fasterxml.jackson.databind.SerializerProvider;

import java.io.IOException;

public class MaskingJsonSerializer extends JsonSerializer<Object> {

    private final MaskingProperties.Rule rule;

    public MaskingJsonSerializer(MaskingProperties.Rule rule) {
        this.rule = rule;
    }

    @Override
    public void serialize(Object value, JsonGenerator gen, SerializerProvider serializers) throws IOException {

        if (value == null) {
            gen.writeNull();
            return;
        }

        String strValue = value.toString();

        if (strValue.isEmpty()) {
            gen.writeString(strValue);
            return;
        }

        String maskedValue = strValue;
        if ("FULL".equalsIgnoreCase(rule.getType())) {
            maskedValue = rule.getCharacter().repeat(strValue.length());
        } else if ("PARTIAL".equalsIgnoreCase(rule.getType())) {
            int visibleChars = rule.getVisibleCharacters();
            if (strValue.length() <= visibleChars) {
                maskedValue = rule.getCharacter().repeat(strValue.length());
            } else {
                String visiblePart = strValue.substring(strValue.length() - visibleChars);
                String maskedPart = rule.getCharacter().repeat(strValue.length() - visibleChars);
                maskedValue = maskedPart + visiblePart;
            }
        }

        gen.writeString(maskedValue);
    }
}