package dev.eidentification.bankid.client.model;

import com.fasterxml.jackson.annotation.JsonFormat;
import dev.eidentification.bankid.client.model.enums.Risk;
import org.jspecify.annotations.Nullable;

import java.time.LocalDate;

/**
 * A final state when an order is successful. The user has provided the security code and completed the order.
 * The completionData includes signature, user information and the OCSP response.
 * RP should verify user information to proceed.
 * RP should retain completion data for future reference, compliance and audit purposes.
 *
 * @param user            Information related to the user.
 * @param device          Information related to the device.
 * @param bankIdIssueDate The date the BankID was issued to the user.
 *                        The issue date of the ID expressed using ISO 8601 date format YYYY-MM-DD with a UTC time zone offset.
 * @param stepUp          Information about extra verifications that were part of the transaction.
 *                        Only present if a step up was required.
 * @param signature       The signature as described in the BankID Signature Profile specification. String. Base64-encoded. XML signature.
 * @param ocspResponse    The OCSP response. String. Base64-encoded.
 *                        The OCSP response is signed by a certificate that has the same issuer as the certificate being verified.
 *                        The OSCP response has an extension for Nonce. The nonce is calculated as:
 *                        SHA-1 hash over the base 64 XML signature encoded as UTF-8.
 *                        12 random bytes is added after the hash.
 *                        The nonce is 32 bytes (20 + 12).
 * @param risk            The risk level of the order. Only present if returnRisk was set in the order, and may be absent
 *                        if the risk could not be calculated.
 */
public record CompletionData(
    User user,
    Device device,
    @JsonFormat(pattern = "uuuu-MM-dd['Z']")
    LocalDate bankIdIssueDate,
    @Nullable
    StepUp stepUp,
    String signature,
    String ocspResponse,
    @Nullable
    Risk risk) {

    /**
     * Information about extra verifications that were part of the transaction. Each field is only present if that
     * identity confirmation was requested.
     *
     * @param mrtd True if the mrtd check was performed and passed, false if it was performed but failed.
     * @param face True if the facial recognition was performed and passed, false if it was performed but failed.
     */
    public record StepUp(@Nullable Boolean mrtd, @Nullable Boolean face) {
    }
}
