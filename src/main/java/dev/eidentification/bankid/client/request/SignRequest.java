package dev.eidentification.bankid.client.request;

import com.fasterxml.jackson.annotation.JsonInclude;
import dev.eidentification.bankid.client.model.App;
import dev.eidentification.bankid.client.model.Requirement;
import dev.eidentification.bankid.client.model.UserNonVisibleData;
import dev.eidentification.bankid.client.model.UserVisibleData;
import dev.eidentification.bankid.client.model.Web;
import dev.eidentification.bankid.client.model.enums.VisibleDataFormat;
import dev.eidentification.bankid.exceptions.BankIdRequirementException;
import dev.eidentification.bankid.internal.Precondition;
import org.jspecify.annotations.Nullable;

import java.util.Objects;
import java.util.StringJoiner;

/**
 * Request to initiates a signing order.
 *
 * @param endUserIp             The user IP address as seen by RP. String, IPv4 and IPv6 is allowed.
 * @param requirement           Requirements on how the auth or sign order must be performed.
 * @param userVisibleData       The text to be displayed and signed. The text can be formatted using CR, LF and CRLF for new lines.
 *                              1--40 000 characters after base 64 encoding.
 * @param userNonVisibleData    Data not displayed for the user. 1-200 000 characters after base 64-encoding.
 * @param userVisibleDataFormat This parameter indicates that userVisibleData holds formatting characters which, will potentially
 *                              make the text displayed to the user nicer to look at.
 * @param returnUrl             The URL the BankID app returns to when an order started on the same device completes.
 *                              Should include a nonce for the session.
 * @param returnRisk            If true, a risk indicator is included in the collect response when the order completes.
 * @param app                   Additional data about the app the order is started from. Can not be combined with web.
 * @param web                   Additional data about the web page the order is started from. Can not be combined with app.
 */
public record SignRequest(
    String endUserIp,

    @Nullable
    @JsonInclude(JsonInclude.Include.NON_NULL)
    Requirement requirement,

    UserVisibleData userVisibleData,

    @Nullable
    @JsonInclude(JsonInclude.Include.NON_NULL)
    UserNonVisibleData userNonVisibleData,

    @Nullable
    @JsonInclude(JsonInclude.Include.NON_NULL)
    VisibleDataFormat userVisibleDataFormat,

    @Nullable
    @JsonInclude(JsonInclude.Include.NON_NULL)
    String returnUrl,

    @Nullable
    @JsonInclude(JsonInclude.Include.NON_NULL)
    Boolean returnRisk,

    @Nullable
    @JsonInclude(JsonInclude.Include.NON_NULL)
    App app,

    @Nullable
    @JsonInclude(JsonInclude.Include.NON_NULL)
    Web web) implements Request {

    /**
     * SignRequest constructor.
     *
     * @throws NullPointerException if {@code endUserIp} or {@code userVisibleData} is {@code null}
     */
    public SignRequest {
        Precondition.nonNull(endUserIp, () -> "EndUserIp cannot be null");
        Precondition.nonNull(userVisibleData, () -> "User visible data cannot be null");

        if (app != null && web != null) {
            throw new BankIdRequirementException("App and web cannot both be set");
        }
    }

    public static SignRequestBuilder builder() {
        return new SignRequestBuilder();
    }

    @Override
    public String getUri() {
        return "sign";
    }

    public static class SignRequestBuilder {
        @Nullable
        private String endUserIp;
        @Nullable
        private Requirement requirement;
        @Nullable
        private UserVisibleData userVisibleData;
        @Nullable
        private UserNonVisibleData userNonVisibleData;
        @Nullable
        private VisibleDataFormat userVisibleDataFormat;
        @Nullable
        private String returnUrl;
        @Nullable
        private Boolean returnRisk;
        @Nullable
        private App app;
        @Nullable
        private Web web;

        private SignRequestBuilder() {
        }

        /**
         * Sets the end user IP address for the SignRequest.
         *
         * @param endUserIp The user IP address as seen by the RP. String, IPv4 and IPv6 is allowed.
         * @return The updated SignRequestBuilder object.
         */
        public SignRequestBuilder endUserIp(final String endUserIp) {
            this.endUserIp = Objects.requireNonNull(endUserIp);
            return this;
        }

        /**
         * Sets the requirement for the SignRequest.
         *
         * @param requirement The requirement for the SignRequest.
         * @return The updated SignRequestBuilder object.
         */
        public SignRequestBuilder requirement(@Nullable final Requirement requirement) {
            this.requirement = requirement;
            return this;
        }

        /**
         * Sets the user visible data for the SignRequest.
         *
         * @param userVisibleData The {@link UserVisibleData} object containing the text to be displayed and signed.
         * @return The updated {@link SignRequestBuilder} object.
         */
        public SignRequestBuilder userVisibleData(final UserVisibleData userVisibleData) {
            this.userVisibleData = Objects.requireNonNull(userVisibleData);
            return this;
        }

        /**
         * Sets the user non-visible data for the SignRequest.
         *
         * @param userNonVisibleData The user non-visible data to be included in the SignRequest. Can be null.
         * @return The updated SignRequestBuilder object.
         */
        public SignRequestBuilder userNonVisibleData(@Nullable final UserNonVisibleData userNonVisibleData) {
            this.userNonVisibleData = userNonVisibleData;
            return this;
        }

        /**
         * Sets the user visible data format for the SignRequest.
         *
         * @param userVisibleDataFormat The format of the user visible data. Use the {@link VisibleDataFormat} enum to specify the format.
         *                              Can be null if no specific format is required.
         * @return The updated SignRequestBuilder object.
         */
        public SignRequestBuilder userVisibleDataFormat(@Nullable final VisibleDataFormat userVisibleDataFormat) {
            this.userVisibleDataFormat = userVisibleDataFormat;
            return this;
        }

        /**
         * Sets the URL the BankID app returns to when an order started on the same device completes.
         *
         * @param returnUrl The return URL, should include a nonce for the session.
         * @return This builder.
         */
        public SignRequestBuilder returnUrl(@Nullable final String returnUrl) {
            this.returnUrl = returnUrl;
            return this;
        }

        /**
         * Sets whether a risk indicator should be included in the collect response when the order completes.
         *
         * @param returnRisk Whether to return the risk indicator.
         * @return This builder.
         */
        public SignRequestBuilder returnRisk(@Nullable final Boolean returnRisk) {
            this.returnRisk = returnRisk;
            return this;
        }

        /**
         * Sets additional data about the app the order is started from. Can not be combined with web.
         *
         * @param app The app data.
         * @return This builder.
         */
        public SignRequestBuilder app(@Nullable final App app) {
            this.app = app;
            return this;
        }

        /**
         * Sets additional data about the web page the order is started from. Can not be combined with app.
         *
         * @param web The web data.
         * @return This builder.
         */
        public SignRequestBuilder web(@Nullable final Web web) {
            this.web = web;
            return this;
        }

        /**
         * Builds a {@link SignRequest}.
         *
         * @return the SignRequest object
         * @throws NullPointerException if {@code endUserIp} or {@code userVisibleData} is {@code null}
         */
        @SuppressWarnings("NullAway")
        public SignRequest build() {
            //noinspection DataFlowIssue
            return new SignRequest(
                this.endUserIp,
                this.requirement,
                this.userVisibleData,
                this.userNonVisibleData,
                this.userVisibleDataFormat,
                this.returnUrl,
                this.returnRisk,
                this.app,
                this.web);
        }

        @Override
        public String toString() {
            return new StringJoiner(", ", SignRequestBuilder.class.getSimpleName() + "[", "]")
                .add("endUserIp='" + endUserIp + "'")
                .add("requirement=" + requirement)
                .add("userVisibleData=" + userVisibleData)
                .add("userNonVisibleData=" + userNonVisibleData)
                .add("userVisibleDataFormat=" + userVisibleDataFormat)
                .add("returnUrl='" + returnUrl + "'")
                .add("returnRisk=" + returnRisk)
                .add("app=" + app)
                .add("web=" + web)
                .toString();
        }
    }
}
