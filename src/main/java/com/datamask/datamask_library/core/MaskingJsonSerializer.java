package com.datamask.datamask_library.core;


import com.datamask.datamask_library.config.MaskingProperties;
import com.fasterxml.jackson.core.JsonGenerator;
import com.fasterxml.jackson.databind.JsonSerializer;
import com.fasterxml.jackson.databind.SerializerProvider;

import java.io.IOException;

// Changed from JsonSerializer<String> to JsonSerializer<Object>
public class MaskingJsonSerializer extends JsonSerializer<Object> {

    private final MaskingProperties.Rule rule;

    public MaskingJsonSerializer(MaskingProperties.Rule rule) {
        this.rule = rule;
    }

    @Override
    public void serialize(Object value, JsonGenerator gen, SerializerProvider serializers) throws IOException {
        // 1. Handle null values safely
        if (value == null) {
            gen.writeNull();
            return;
        }

        // 2. Safely convert the Object to a String
        String strValue = value.toString();

        if (strValue.isEmpty()) {
            gen.writeString(strValue);
            return;
        }

        // 3. Apply the masking logic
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