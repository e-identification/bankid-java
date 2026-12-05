package dev.eidentification.bankid.client.request;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
import dev.eidentification.bankid.UnitTest;
import dev.eidentification.bankid.client.model.App;
import dev.eidentification.bankid.client.model.PhoneRequirement;
import dev.eidentification.bankid.client.model.Requirement;
import dev.eidentification.bankid.client.model.UserVisibleData;
import dev.eidentification.bankid.client.model.Web;
import dev.eidentification.bankid.client.model.enums.CardReader;
import dev.eidentification.bankid.client.model.enums.StepUpType;
import dev.eidentification.bankid.exceptions.BankIdRequirementException;
import dev.eidentification.bankid.internal.http.ObjectMapperFactory;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

class RequestSerializationUnitTest extends UnitTest {

    private final ObjectMapper objectMapper = ObjectMapperFactory.create();

    @Test
    void givenRequirement_whenSerialize_thenMatchesApiFormat() throws JsonProcessingException {
        final Requirement requirement = Requirement.builder()
            .pinCode(true)
            .cardReader(CardReader.CLASS1)
            .certificatePolicies("1.2.752.78.1.1", "1.2.752.78.1.2")
            .personalNumber("200001012384")
            .stepUp(StepUpType.MRTD, StepUpType.FACE)
            .build();

        final JsonNode result = objectMapper.readTree(objectMapper.writeValueAsString(requirement));

        Assertions.assertEquals(objectMapper.readTree("""
            {
              "pinCode": true,
              "cardReader": "class1",
              "certificatePolicies": ["1.2.752.78.1.1", "1.2.752.78.1.2"],
              "personalNumber": "200001012384",
              "stepUp": ["mrtd", "face"]
            }"""), result);
    }

    @Test
    void givenPhoneRequirement_whenSerialize_thenMatchesApiFormat() throws JsonProcessingException {
        final PhoneRequirement requirement = PhoneRequirement.builder()
            .cardReader(CardReader.CLASS2)
            .certificatePolicies("1.2.752.78.1.2")
            .mrtd(true)
            .build();

        final JsonNode result = objectMapper.readTree(objectMapper.writeValueAsString(requirement));

        Assertions.assertEquals(objectMapper.readTree("""
            {
              "cardReader": "class2",
              "certificatePolicies": ["1.2.752.78.1.2"],
              "mrtd": true
            }"""), result);
    }

    @Test
    void givenMrtdAndStepUp_whenBuild_thenThrows() {
        Assertions.assertThrows(BankIdRequirementException.class, () -> Requirement.builder()
            .mrtd(true)
            .stepUp(StepUpType.MRTD)
            .build());
    }

    @Test
    void givenAuthenticationRequestWithWeb_whenSerialize_thenMatchesApiFormat() throws JsonProcessingException {
        final AuthenticationRequest request = AuthenticationRequest.builder()
            .endUserIp("192.168.1.2")
            .returnUrl("https://bankid.example/auth/login_page#nonce=a3618c72")
            .returnRisk(true)
            .web(Web.builder()
                .referringDomain("example.com")
                .userAgent("Mozilla/5.0")
                .deviceIdentifier("f1e3813ab36f114d")
                .build())
            .build();

        final JsonNode result = objectMapper.readTree(objectMapper.writeValueAsString(request));

        Assertions.assertEquals(objectMapper.readTree("""
            {
              "endUserIp": "192.168.1.2",
              "returnUrl": "https://bankid.example/auth/login_page#nonce=a3618c72",
              "returnRisk": true,
              "web": {
                "referringDomain": "example.com",
                "userAgent": "Mozilla/5.0",
                "deviceIdentifier": "f1e3813ab36f114d"
              }
            }"""), result);
    }

    @Test
    void givenSignRequestWithApp_whenSerialize_thenMatchesApiFormat() throws JsonProcessingException {
        final SignRequest request = SignRequest.builder()
            .endUserIp("192.168.1.2")
            .userVisibleData(UserVisibleData.of("Hello"))
            .app(App.builder()
                .appIdentifier("com.example.app")
                .deviceOS("IOS 16.7.7")
                .build())
            .build();

        final JsonNode result = objectMapper.readTree(objectMapper.writeValueAsString(request));

        Assertions.assertEquals("192.168.1.2", result.get("endUserIp").asText());
        Assertions.assertTrue(result.hasNonNull("userVisibleData"));
        Assertions.assertEquals(objectMapper.readTree("""
            {
              "appIdentifier": "com.example.app",
              "deviceOS": "IOS 16.7.7"
            }"""), result.get("app"));
        Assertions.assertFalse(result.has("web"));
        Assertions.assertFalse(result.has("returnUrl"));
        Assertions.assertFalse(result.has("returnRisk"));
    }

    @Test
    void givenAppAndWeb_whenBuild_thenThrows() {
        Assertions.assertThrows(BankIdRequirementException.class, () -> AuthenticationRequest.builder()
            .endUserIp("192.168.1.2")
            .app(App.builder().appIdentifier("com.example.app").build())
            .web(Web.builder().referringDomain("example.com").build())
            .build());
    }
}
