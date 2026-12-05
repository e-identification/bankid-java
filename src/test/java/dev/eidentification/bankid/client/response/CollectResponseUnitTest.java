package dev.eidentification.bankid.client.response;

import com.fasterxml.jackson.databind.ObjectMapper;
import dev.eidentification.bankid.UnitTest;
import dev.eidentification.bankid.client.model.CompletionData;
import dev.eidentification.bankid.client.model.HintType;
import dev.eidentification.bankid.client.model.enums.HintCode;
import dev.eidentification.bankid.client.model.enums.Risk;
import dev.eidentification.bankid.client.model.enums.Status;
import dev.eidentification.bankid.internal.http.ObjectMapperFactory;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

import java.io.IOException;
import java.io.InputStream;
import java.time.LocalDate;
import java.util.Objects;

class CollectResponseUnitTest extends UnitTest {

    private final ObjectMapper objectMapper = ObjectMapperFactory.create();

    @Test
    void givenCompleteResponse_whenDeserialize_thenCompletionDataIsMapped() throws IOException {
        final CollectResponse result;
        try (InputStream inputStream = Objects.requireNonNull(getClass().getResourceAsStream("/collect_response.json"))) {
            result = objectMapper.readValue(inputStream, CollectResponse.class);
        }

        Assertions.assertEquals("131daac9-16c6-4618-beb0-365768f37288", result.getOrderRef());
        Assertions.assertEquals(Status.COMPLETE, result.getStatus());
        Assertions.assertNull(result.getHint());

        final CompletionData completionData = Objects.requireNonNull(result.getCompletionData());
        Assertions.assertEquals("190000000000", completionData.user().personalNumber());
        Assertions.assertEquals("Karl Karlsson", completionData.user().name());
        Assertions.assertEquals("192.168.0.1", completionData.device().ipAddress());
        Assertions.assertEquals("OZvYM9VvyiAmG7NA5jU5zqGcVpo=", completionData.device().uhi());
        Assertions.assertEquals(LocalDate.of(2020, 2, 1), completionData.bankIdIssueDate());
        Assertions.assertEquals(new CompletionData.StepUp(true, null), completionData.stepUp());
        Assertions.assertEquals("<base64-encoded data>", completionData.signature());
        Assertions.assertEquals("<base64-encoded data>", completionData.ocspResponse());
        Assertions.assertEquals(Risk.LOW, completionData.risk());
    }

    @Test
    void givenFaceStepUpAndUnknownRisk_whenDeserialize_thenMapped() throws IOException {
        final String json = """
            {
              "orderRef": "131daac9-16c6-4618-beb0-365768f37288",
              "status": "complete",
              "completionData": {
                "stepUp": {
                  "face": true,
                  "mrtd": false
                },
                "risk": "extreme"
              }
            }""";

        final CollectResponse result = objectMapper.readValue(json, CollectResponse.class);

        final CompletionData completionData = Objects.requireNonNull(result.getCompletionData());
        Assertions.assertEquals(new CompletionData.StepUp(false, true), completionData.stepUp());
        Assertions.assertEquals(Risk.UNKNOWN, completionData.risk());
    }

    @Test
    void givenIssueDateWithUtcSuffix_whenDeserialize_thenIssueDateIsMapped() throws IOException {
        final String json = """
            {
              "orderRef": "131daac9-16c6-4618-beb0-365768f37288",
              "status": "complete",
              "completionData": {
                "bankIdIssueDate": "2025-08-09Z"
              }
            }""";

        final CollectResponse result = objectMapper.readValue(json, CollectResponse.class);

        final CompletionData completionData = Objects.requireNonNull(result.getCompletionData());
        Assertions.assertEquals(LocalDate.of(2025, 8, 9), completionData.bankIdIssueDate());
        Assertions.assertNull(completionData.stepUp());
        Assertions.assertNull(completionData.risk());
    }

    @Test
    void givenPendingResponse_whenDeserialize_thenHintIsMapped() throws IOException {
        final String json = """
            {
              "orderRef": "131daac9-16c6-4618-beb0-365768f37288",
              "status": "pending",
              "hintCode": "outstandingTransaction"
            }""";

        final CollectResponse result = objectMapper.readValue(json, CollectResponse.class);

        Assertions.assertEquals(Status.PENDING, result.getStatus());
        Assertions.assertEquals(HintType.of("outstandingTransaction", HintCode.OUTSTANDING_TRANSACTION), result.getHint());
        Assertions.assertNull(result.getCompletionData());
    }

    @Test
    void givenPendingResponses_whenEqualsAndHashCode_thenNoException() {
        final HintType hint = HintType.of("started", HintCode.STARTED);
        final CollectResponse first = new CollectResponse("orderRef", Status.PENDING, hint, null);
        final CollectResponse second = new CollectResponse("orderRef", Status.PENDING, hint, null);

        Assertions.assertEquals(first, second);
        Assertions.assertEquals(first.hashCode(), second.hashCode());
    }
}
