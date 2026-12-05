package dev.eidentification.bankid.client.model.enums;

import com.fasterxml.jackson.annotation.JsonValue;

/**
 * The identity confirmations a user can be required to perform as a step up.
 */
public enum StepUpType {

    /**
     * Confirm identity with a valid Swedish passport or national ID card.
     */
    MRTD("mrtd"),

    /**
     * Confirm identity with facial recognition. Not supported as the only step up option.
     */
    FACE("face");

    private final String code;

    StepUpType(final String code) {
        this.code = code;
    }

    @JsonValue
    public String getCode() {
        return this.code;
    }
}
