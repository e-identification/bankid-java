package dev.eidentification.bankid.client.model;

import com.fasterxml.jackson.annotation.JsonInclude;
import org.jspecify.annotations.Nullable;

/**
 * Additional data included when an order is started from your web page. Improves the risk assessment of the order.
 * <p>
 * Either {@code app} or {@code web} may be sent, not both. At least one member must be specified.
 *
 * @param referringDomain  The domain that starts the BankID app, e.g. "example.com". Punycode encoded for international domain names.
 * @param userAgent        The user agent of the user interacting with your web page.
 * @param deviceIdentifier The identifier of the user's browser. Should persist across sessions, do not use a session cookie.
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
public record Web(
    @Nullable String referringDomain,
    @Nullable String userAgent,
    @Nullable String deviceIdentifier) {

    public static WebBuilder builder() {
        return new WebBuilder();
    }

    public static class WebBuilder {
        @Nullable
        private String referringDomain;
        @Nullable
        private String userAgent;
        @Nullable
        private String deviceIdentifier;

        WebBuilder() {
        }

        public WebBuilder referringDomain(@Nullable final String referringDomain) {
            this.referringDomain = referringDomain;
            return this;
        }

        public WebBuilder userAgent(@Nullable final String userAgent) {
            this.userAgent = userAgent;
            return this;
        }

        public WebBuilder deviceIdentifier(@Nullable final String deviceIdentifier) {
            this.deviceIdentifier = deviceIdentifier;
            return this;
        }

        public Web build() {
            return new Web(referringDomain, userAgent, deviceIdentifier);
        }
    }
}
