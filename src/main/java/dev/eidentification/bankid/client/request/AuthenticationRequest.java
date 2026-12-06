package dev.eidentification.bankid.client.request;

import com.fasterxml.jackson.annotation.JsonInclude;
import dev.eidentification.bankid.internal.Precondition;
import dev.eidentification.bankid.client.model.App;
import dev.eidentification.bankid.client.model.Requirement;
import dev.eidentification.bankid.client.model.UserNonVisibleData;
import dev.eidentification.bankid.client.model.UserVisibleData;
import dev.eidentification.bankid.client.model.Web;
import dev.eidentification.bankid.client.model.enums.VisibleDataFormat;
import dev.eidentification.bankid.exceptions.BankIdRequirementException;
import org.jspecify.annotations.Nullable;

import java.util.Objects;
import java.util.StringJoiner;

/**
 * Represents an authentication request.
 *
 * @param endUserIp             The user IP address as seen by RP. String, IPv4 and IPv6 is allowed.
 * @param requirement           Requirements on how the auth or sign order must be performed.
 * @param userVisibleData       The text to be displayed and signed. The text can be formatted using CR, LF and CRLF for new lines.
 *                              1--40 000 characters after base 64 encoding.
 * @param userNonVisibleData    Data not displayed for the user.
 *                              1-200 000 characters after base 64-encoding.
 * @param userVisibleDataFormat This parameter indicates that userVisibleData holds formatting characters which, will potentially
 *                              make the text displayed to the user nicer to look at.
 * @param returnUrl             The URL the BankID app returns to when an order started on the same device completes.
 *                              Should include a nonce for the session.
 * @param returnRisk            If true, a risk indicator is included in the collect response when the order completes.
 * @param app                   Additional data about the app the order is started from. Can not be combined with web.
 * @param web                   Additional data about the web page the order is started from. Can not be combined with app.
 */
public record AuthenticationRequest(
    String endUserIp,

    @Nullable
    @JsonInclude(JsonInclude.Include.NON_NULL)
    Requirement requirement,

    @Nullable
    @JsonInclude(JsonInclude.Include.NON_NULL)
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
     * AuthenticationRequest constructor.
     *
     * @throws NullPointerException if {@code endUserIp} is {@code null}
     */
    public AuthenticationRequest {
        Precondition.nonNull(endUserIp, () -> "EndUserIp cannot be null");

        if (app != null && web != null) {
            throw new BankIdRequirementException("App and web cannot both be set");
        }
    }

    /**
     * Creates a new instance of AuthenticationRequestBuilder.
     *
     * @return A new instance of AuthenticationRequestBuilder.
     */
    public static AuthenticationRequestBuilder builder() {
        return new AuthenticationRequestBuilder();
    }

    /**
     * Returns the URI of the authentication request.
     *
     * @return The URI of the authentication request.
     */
    @Override
    public String getUri() {
        return "auth";
    }

    public static class AuthenticationRequestBuilder {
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

        private AuthenticationRequestBuilder() {
        }

        /**
         * Sets the end user IP address for the authentication request.
         *
         * @param endUserIp The user IP address as seen by RP.
         * @return This AuthenticationRequestBuilder instance.
         * @throws NullPointerException if endUserIp is null.
         */
        public AuthenticationRequestBuilder endUserIp(final String endUserIp) {
            this.endUserIp = Objects.requireNonNull(endUserIp);
            return this;
        }

        /**
         * Sets the requirement for the authentication request.
         *
         * @param requirement The requirement object describing how the signature must be created and verified.
         *                    This parameter can be null if no specific requirement is needed.
         * @return This AuthenticationRequestBuilder instance.
         */
        public AuthenticationRequestBuilder requirement(@Nullable final Requirement requirement) {
            this.requirement = requirement;
            return this;
        }

        /**
         * Sets the user visible data for the authentication request.
         *
         * @param userVisibleData The user visible data to be set. This parameter can be null if no user visible data is needed.
         * @return This AuthenticationRequestBuilder instance.
         */
        public AuthenticationRequestBuilder userVisibleData(@Nullable final UserVisibleData userVisibleData) {
            this.userVisibleData = userVisibleData;
            return this;
        }

        /**
         * Sets the user non-visible data for the authentication request.
         *
         * @param userNonVisibleData The user non-visible data to be set. This parameter can be null if no user non-visible data is needed.
         * @return This AuthenticationRequestBuilder instance.
         */
        public AuthenticationRequestBuilder userNonVisibleData(@Nullable final UserNonVisibleData userNonVisibleData) {
            this.userNonVisibleData = userNonVisibleData;
            return this;
        }

        /**
         * Sets the user visible data format for the authentication request.
         *
         * @param userVisibleDataFormat The user visible data format to be set. This parameter can be null if no specific format is needed.
         * @return This AuthenticationRequestBuilder instance.
         */
        public AuthenticationRequestBuilder userVisibleDataFormat(@Nullable final VisibleDataFormat userVisibleDataFormat) {
            this.userVisibleDataFormat = userVisibleDataFormat;
            return this;
        }

        /**
         * Sets the URL the BankID app returns to when an order started on the same device completes.
         *
         * @param returnUrl The return URL, should include a nonce for the session.
         * @return This builder.
         */
        public AuthenticationRequestBuilder returnUrl(@Nullable final String returnUrl) {
            this.returnUrl = returnUrl;
            return this;
        }

        /**
         * Sets whether a risk indicator should be included in the collect response when the order completes.
         *
         * @param returnRisk Whether to return the risk indicator.
         * @return This builder.
         */
        public AuthenticationRequestBuilder returnRisk(@Nullable final Boolean returnRisk) {
            this.returnRisk = returnRisk;
            return this;
        }

        /**
         * Sets additional data about the app the order is started from. Can not be combined with web.
         *
         * @param app The app data.
         * @return This builder.
         */
        public AuthenticationRequestBuilder app(@Nullable final App app) {
            this.app = app;
            return this;
        }

        /**
         * Sets additional data about the web page the order is started from. Can not be combined with app.
         *
         * @param web The web data.
         * @return This builder.
         */
        public AuthenticationRequestBuilder web(@Nullable final Web web) {
            this.web = web;
            return this;
        }

        /**
         * Builds an AuthenticationRequest object with the provided parameters.
         *
         * @return The built AuthenticationRequest object.
         */
        @SuppressWarnings("NullAway")
        public AuthenticationRequest build() {
            //noinspection DataFlowIssue
            return new AuthenticationRequest(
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
            return new StringJoiner(", ", AuthenticationRequestBuilder.class.getSimpleName() + "[", "]")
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
