package com.datamask.datamask_library.config;

import org.springframework.boot.context.properties.ConfigurationProperties;

import java.util.HashMap;
import java.util.Map;

@ConfigurationProperties(prefix = "masking")
public class MaskingProperties {

    private boolean enabled = false;
    private Map<String, Rule> rules = new HashMap<>();

    // Getters and Setters are required for Spring to bind properties!
    public boolean isEnabled() {
        return enabled;
    }

    public void setEnabled(boolean enabled) {
        this.enabled = enabled;
    }

    public Map<String, Rule> getRules() {
        return rules;
    }

    public void setRules(Map<String, Rule> rules) {
        this.rules = rules;
    }

    public static class Rule {
        private String type = "FULL"; // FULL or PARTIAL
        private String character = "*";
        private int visibleCharacters = 4;

        // Getters and Setters
        public String getType() {
            return type;
        }

        public void setType(String type) {
            this.type = type;
        }

        public String getCharacter() {
            return character;
        }

        public void setCharacter(String character) {
            this.character = character;
        }

        public int getVisibleCharacters() {
            return visibleCharacters;
        }

        public void setVisibleCharacters(int visibleCharacters) {
            this.visibleCharacters = visibleCharacters;
        }
    }
}
