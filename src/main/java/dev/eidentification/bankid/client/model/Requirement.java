package dev.eidentification.bankid.client.model;

import com.fasterxml.jackson.annotation.JsonInclude;
import dev.eidentification.bankid.client.model.enums.CardReader;
import dev.eidentification.bankid.client.model.enums.StepUpType;
import dev.eidentification.bankid.exceptions.BankIdRequirementException;
import org.jspecify.annotations.Nullable;

import java.util.List;

/**
 * RP may use the requirement parameter to describe how a signature must be created and verified.
 * A typical use case is to require Mobile BankID or a certain card reader.
 * A requirement can be set for both auth and sign orders.
 *
 * @param pinCode             Users are required to sign the transaction with their PIN code, even if they have biometrics activated.
 * @param cardReader          "class1" (default) – The transaction must be performed using a card reader where the PIN code is entered
 *                            on a computer keyboard, or a card reader of higher class.
 *                            <p>
 *                            "class2" – The transaction must be performed using a card reader where the PIN code is entered
 *                            on the reader, or a reader of higher class.
 *                            <p>
 *                            "no value" – defaults to "class1". This condition should be combined with a certificatePolicies
 *                            for a smart card to avoid undefined behaviour.
 * @param certificatePolicies The oid in certificate policies in the user certificate. List of String.
 *                            One wildcard is allowed from position 5 and forward i.e. "1.2.752.78.*".
 * @param personalNumber      The personal number of the user. String 12 digits. Century must be included.
 *                            If the personal number is excluded, the client must be started with the autoStartToken returned in the response.
 * @param mrtd                Users are required to confirm their identity with a valid Swedish passport or national ID card.
 *                            Can not be combined with stepUp.
 * @param stepUp              Users are required to perform a step up, using one of the given identity confirmations.
 *                            Can not be combined with mrtd.
 */
public record Requirement(
    @Nullable
    @JsonInclude(JsonInclude.Include.NON_NULL)
    Boolean pinCode,

    @Nullable
    @JsonInclude(JsonInclude.Include.NON_NULL)
    CardReader cardReader,

    @Nullable
    @JsonInclude(JsonInclude.Include.NON_NULL)
    List<String> certificatePolicies,

    @Nullable
    @JsonInclude(JsonInclude.Include.NON_NULL)
    String personalNumber,

    @Nullable
    @JsonInclude(JsonInclude.Include.NON_NULL)
    Boolean mrtd,

    @Nullable
    @JsonInclude(JsonInclude.Include.NON_NULL)
    List<StepUpType> stepUp) {

    public Requirement {
        certificatePolicies = certificatePolicies == null ? null : List.copyOf(certificatePolicies);
        stepUp = stepUp == null ? null : List.copyOf(stepUp);

        if (mrtd != null && stepUp != null) {
            throw new BankIdRequirementException("Mrtd and stepUp cannot both be set");
        }
    }

    /**
     * Returns a new instance of RequirementBuilder.
     *
     * @return The RequirementBuilder object.
     */
    public static RequirementBuilder builder() {
        return new RequirementBuilder();
    }

    /**
     * A builder class for creating Requirement objects.
     */
    public static class RequirementBuilder {
        @Nullable
        private Boolean pinCode;
        @Nullable
        private CardReader cardReader;
        @Nullable
        private List<String> certificatePolicies;
        @Nullable
        private String personalNumber;

        @Nullable
        private Boolean mrtd;
        @Nullable
        private List<StepUpType> stepUp;

        RequirementBuilder() {
        }

        /**
         * Sets the pinCode requirement for the signature.
         *
         * @param pinCode Boolean value indicating whether users are required to sign the transaction with their PIN code.
         *                If set to true, users must provide their PIN code even if they have biometrics activated.
         *                If set to false, users can sign the transaction with biometrics if available.
         * @return The RequirementBuilder object to allow method chaining.
         */
        public RequirementBuilder pinCode(@Nullable final Boolean pinCode) {
            this.pinCode = pinCode;
            return this;
        }

        /**
         * Sets the card reader requirement for the signature.
         *
         * @param cardReader The card reader requirement for the signature. The valid values are "class1" and "class2".
         * @return The RequirementBuilder object to allow method chaining.
         */
        public RequirementBuilder cardReader(@Nullable final CardReader cardReader) {
            this.cardReader = cardReader;
            return this;
        }

        /**
         * Sets the certificate policies requirement for the signature.
         *
         * @param certificatePolicies The oid in certificate policies in the user certificate. List of String.
         *                            One wildcard "" is allowed from position 5 and forward i.e. 1.2.752.78.
         * @return The RequirementBuilder object to allow method chaining.
         */
        public RequirementBuilder certificatePolicies(@Nullable final List<String> certificatePolicies) {
            this.certificatePolicies = certificatePolicies == null ? null : List.copyOf(certificatePolicies);
            return this;
        }

        /**
         * Sets the certificate policies requirement.
         *
         * @param certificatePolicies The oids in certificate policies in the user certificate.
         * @return This builder.
         */
        public RequirementBuilder certificatePolicies(final String... certificatePolicies) {
            this.certificatePolicies = List.of(certificatePolicies);
            return this;
        }

        /**
         * Sets whether users are required to confirm their identity with a valid Swedish passport or national ID card.
         * Can not be combined with stepUp.
         *
         * @param mrtd Whether an MRTD check is required.
         * @return This builder.
         */
        public RequirementBuilder mrtd(@Nullable final Boolean mrtd) {
            this.mrtd = mrtd;
            return this;
        }

        /**
         * Sets the step up requirement. The user may choose between the given identity confirmations.
         * Can not be combined with mrtd.
         *
         * @param stepUp The allowed identity confirmations.
         * @return This builder.
         */
        public RequirementBuilder stepUp(@Nullable final List<StepUpType> stepUp) {
            this.stepUp = stepUp == null ? null : List.copyOf(stepUp);
            return this;
        }

        /**
         * Sets the step up requirement. The user may choose between the given identity confirmations.
         * Can not be combined with mrtd.
         *
         * @param stepUp The allowed identity confirmations.
         * @return This builder.
         */
        public RequirementBuilder stepUp(final StepUpType... stepUp) {
            this.stepUp = List.of(stepUp);
            return this;
        }

        /**
         * Sets the personal number requirement for the signature.
         *
         * @param personalNumber The personal number of the user. Should be a string of 12 digits, including the century.
         *                       If the personal number is excluded, the client must be started with the autoStartToken returned in the response.
         * @return The RequirementBuilder object to allow method chaining.
         */
        public RequirementBuilder personalNumber(@Nullable final String personalNumber) {
            this.personalNumber = personalNumber;
            return this;
        }

        /**
         * Builds a Requirement object based on the set parameters.
         *
         * @return The built Requirement object.
         */
        public Requirement build() {
            return new Requirement(this.pinCode, this.cardReader, this.certificatePolicies, this.personalNumber, this.mrtd, this.stepUp);
        }

        @Override
        public String toString() {
            return "Requirement.RequirementBuilder(pinCode=" + this.pinCode + ", cardReader=" + this.cardReader + ", certificatePolicies=" +
                this.certificatePolicies + ", personalNumber=" + this.personalNumber + ", mrtd=" + this.mrtd + ", stepUp=" + this.stepUp + ")";
        }
    }
}
