package dev.eidentification.bankid.internal.http;

import com.fasterxml.jackson.databind.DeserializationFeature;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.databind.json.JsonMapper;
import com.fasterxml.jackson.datatype.jsr310.JavaTimeModule;
import dev.eidentification.bankid.internal.annotations.Internal;

@Internal
public final class ObjectMapperFactory {

    private ObjectMapperFactory() {
    }

    /**
     * Returns an {@link ObjectMapper} configured for the BankID API.
     * <p>
     * Unknown properties are ignored, since the BankID API may add new fields to a response without a version change.
     *
     * @return the object mapper
     */
    public static ObjectMapper create() {
        return JsonMapper.builder()
            .addModule(new JavaTimeModule())
            .configure(DeserializationFeature.FAIL_ON_UNKNOWN_PROPERTIES, false)
            .build();
    }
}
