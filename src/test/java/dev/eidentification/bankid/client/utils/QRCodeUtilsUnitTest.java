package dev.eidentification.bankid.client.utils;

import dev.eidentification.bankid.UnitTest;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

import java.time.Instant;
import java.time.LocalDateTime;

import static org.junit.jupiter.api.Assertions.assertThrows;

class QRCodeUtilsUnitTest extends UnitTest {

    @Test
    void qrCode() {
        var result = QRCodeUtils.qrCode("67df3917-fa0d-44e5-b327-edcc928297f8", "d28db9a7-4cde-429e-a983-359be676944c", Instant.now());

        Assertions.assertEquals("bankid.67df3917-fa0d-44e5-b327-edcc928297f8.0.dc69358e712458a66a7525beef148ae8526b1c71610eff2c16cdffb4cdac9bf8", result);
    }

    @Test
    void qrCodeWithElapsedTime() {
        var result = QRCodeUtils.qrCode("67df3917-fa0d-44e5-b327-edcc928297f8", "d28db9a7-4cde-429e-a983-359be676944c",
            Instant.now().minusSeconds(1));

        Assertions.assertEquals("bankid.67df3917-fa0d-44e5-b327-edcc928297f8.1.949d559bf23403952a94d103e67743126381eda00f0b3cbddbf7c96b1adcbce2", result);
    }

    @Test
    @SuppressWarnings("deprecation")
    void qrCodeWithLocalDateTime() {
        var result = QRCodeUtils.qrCode("67df3917-fa0d-44e5-b327-edcc928297f8", "d28db9a7-4cde-429e-a983-359be676944c", LocalDateTime.now());

        Assertions.assertEquals("bankid.67df3917-fa0d-44e5-b327-edcc928297f8.0.dc69358e712458a66a7525beef148ae8526b1c71610eff2c16cdffb4cdac9bf8", result);
    }

    @Test
    public void qrCodeWithNullPointerException() {
        String qrStartToken = "startTokenTest";
        String qrStartSecret = null; // set to null or any values that lead to exception
        Instant orderTime = Instant.parse("2023-03-04T15:30:00Z");

        assertThrows(NullPointerException.class, () -> QRCodeUtils.qrCode(qrStartToken, qrStartSecret, orderTime));
    }

}