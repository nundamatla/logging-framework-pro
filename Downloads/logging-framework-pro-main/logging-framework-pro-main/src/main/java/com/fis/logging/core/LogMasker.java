
/*
 * =============================================================================
 * (c) 2026 Fidelity National Information Services, Inc. and/or its subsidiaries
 * - All Rights Reserved worldwide.
 * ---------------------------------------------------------------------------
 * This document is protected under the trade secret and copyright laws as the
 * property of Fidelity National Information Services, Inc. and/or its
 * subsidiaries. Copying, reproduction or distribution should be limited and only
 * to employees with a 'need to know' to do their job. Any disclosure of this
 * document to third parties is strictly prohibited.
 * =============================================================================
 */
package com.fis.logging.core;

import java.util.Map;
import java.util.Set;

/**
 * Utility class that masks sensitive fields in logs to prevent exposure of confidential data.
 */
public class LogMasker {

    private static final String MASK = "****";

    // Default set of sensitive fields that should always be masked.
    private static final Set<String> DEFAULT_MASK_FIELDS = Set.of(
            "password", "newPassword", "confirmPassword",
            "authToken", "jwt", "accessToken",
            "cardNumber", "cvv", "ssn"
    );

    private final Set<String> maskFields;

    public LogMasker() {
        this.maskFields = DEFAULT_MASK_FIELDS;
    }

    public LogMasker(Set<String> customFields) {
        this.maskFields = customFields;
    }

    // Masks a single key-value pair if the key is marked as sensitive.
    public Map<String, String> mask(Map<String, String> props) {
        if (props == null) return null;

        props.replaceAll((key, value) -> maskFields.contains(key) ? MASK : value);
        return props;
    }

    public String mask(String key, String value) {
        return maskFields.contains(key) ? MASK : value;
    }

    public String mask(String input) {

        if (input == null) {
            return null;
        }

        return input
                .replaceAll("(?i)password=[^&\\s]+", "password=****")
                .replaceAll("(?i)token=[^&\\s]+", "token=****");
    }

}