package dev.eidentification.bankid.client.model.enums;

import com.fasterxml.jackson.annotation.JsonCreator;

import java.util.Arrays;

/**
 * The risk level of an order, returned in the completion data if {@code returnRisk} was set in the order.
 */
public enum Risk {

    /**
     * No or low risk identified in the available order data.
     */
    LOW("low"),

    /**
     * Might require further action, investigation or follow-up based on the order data.
     */
    MODERATE("moderate"),

    /**
     * The order should be blocked or cancelled and needs further action, investigation or follow-up.
     */
    HIGH("high"),

    /**
     * New risk levels may be introduced without prior notice.
     */
    UNKNOWN("");

    private final String code;

    Risk(final String code) {
        this.code = code;
    }

    @JsonCreator
    public static Risk of(final String code) {
        return Arrays.stream(values())
            .filter(it -> it.code.equals(code))
            .findFirst()
            .orElse(Risk.UNKNOWN);
    }

    public String getCode() {
        return this.code;
    }
}
