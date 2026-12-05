package dev.eidentification.bankid.client.model;

import com.fasterxml.jackson.annotation.JsonInclude;
import org.jspecify.annotations.Nullable;

/**
 * Additional data included when an order is started from your app. Improves the risk assessment of the order.
 * <p>
 * Either {@code app} or {@code web} may be sent, not both. At least one member must be specified.
 *
 * @param appIdentifier    The identifier of your application. The package name on Android and the bundle identifier on iOS.
 * @param deviceOS         The device operating system where your app is running, e.g. "ANDROID 14.0".
 * @param deviceModelName  The model of the device your app is running on, e.g. "Apple iPhone14,3".
 * @param deviceIdentifier The identifier of the device your client is running on. Should not be tied to a single user
 *                         and preferably remain the same if your app is reinstalled.
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
public record App(
    @Nullable String appIdentifier,
    @Nullable String deviceOS,
    @Nullable String deviceModelName,
    @Nullable String deviceIdentifier) {

    public static AppBuilder builder() {
        return new AppBuilder();
    }

    public static class AppBuilder {
        @Nullable
        private String appIdentifier;
        @Nullable
        private String deviceOS;
        @Nullable
        private String deviceModelName;
        @Nullable
        private String deviceIdentifier;

        AppBuilder() {
        }

        public AppBuilder appIdentifier(@Nullable final String appIdentifier) {
            this.appIdentifier = appIdentifier;
            return this;
        }

        public AppBuilder deviceOS(@Nullable final String deviceOS) {
            this.deviceOS = deviceOS;
            return this;
        }

        public AppBuilder deviceModelName(@Nullable final String deviceModelName) {
            this.deviceModelName = deviceModelName;
            return this;
        }

        public AppBuilder deviceIdentifier(@Nullable final String deviceIdentifier) {
            this.deviceIdentifier = deviceIdentifier;
            return this;
        }

        public App build() {
            return new App(appIdentifier, deviceOS, deviceModelName, deviceIdentifier);
        }
    }
}
