package com.accenture.liq.nacha.old_classes;

import org.apache.commons.lang3.StringUtils;

public enum Justify {
    RIGHT {
        public String justify(String input, int maxLen, char charToPadWith) {
            StringBuilder result = new StringBuilder("");
            if (input != null) {
                input = StringUtils.trimToEmpty(input);
                int curLength = input.length();
                if (curLength > maxLen) {
                    result.append(StringUtils.substring(input, curLength - maxLen, curLength));
                }
                else {
                    result.append(StringUtils.leftPad(input, maxLen, charToPadWith));
                }
            }
            return result.toString();
        }
    },
    LEFT {
        public String justify(String input, int maxLen, char charToPadWith) {
            StringBuilder result = new StringBuilder("");
            if (input != null) {
                input = StringUtils.trimToEmpty(input);
                int curLength = input.length();
                if (curLength > maxLen) {
                    result.append(StringUtils.substring(input, 0, maxLen));
                }
                else {
                    result.append(StringUtils.rightPad(input, maxLen, charToPadWith));
                }
            }
            return result.toString();
        }
    },
    NONE {
        public String justify(String input, int maxLen, char charToPadWith) {
            return input;
        }
    };

    public abstract String justify(String input, int maxLen, char charToPadWith);

}
