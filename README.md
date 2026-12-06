[![Continuous Integration](https://github.com/e-identification/bankid-java/workflows/ci/badge.svg)](https://github.com/e-identification/bankid-java/actions)
[![License](https://img.shields.io/github/license/e-identification/bankid-java)](https://github.com/e-identification/bankid-java/blob/master/LICENSE)

# BankID SDK

SDK to interact with the BankID Relying Party API v6.0.

## Documentation
See the project's [Javadoc](https://e-identification.github.io/bankid-java/).

## Installation

The artifact is available through Maven Central via Sonatype.

### Maven

```xml

<dependency>
    <groupId>dev.eidentification</groupId>
    <artifactId>bankid-sdk</artifactId>
    <version>0.17.0</version>
</dependency>
```

### Gradle

```
implementation 'dev.eidentification:bankid-sdk:0.17.0'
```

## Changelog

Please see the [releases](https://github.com/e-identification/bankid-java/releases) for a release history and indications
on how to upgrade from one version to another.

## Contributing

If you find any problems or have suggestions about this library, please submit an issue. Moreover, any pull request,
code review and feedback are welcome.

## Code Guide

We use GitHub Actions to make sure the codebase is consistent and continuously tested (`gradle check`). We try to keep
comments at a maximum of 120 characters of length and code at 120.

## General Usage

```java
import static dev.eidentification.bankid.configuration.Configuration.URL_TEST;

import dev.eidentification.bankid.BankId;
import dev.eidentification.bankid.client.model.Web;
import dev.eidentification.bankid.client.model.enums.Status;
import dev.eidentification.bankid.client.request.AuthenticationRequest;
import dev.eidentification.bankid.client.request.CollectRequest;
import dev.eidentification.bankid.client.response.AuthenticateResponse;
import dev.eidentification.bankid.client.response.CollectResponse;
import dev.eidentification.bankid.client.utils.QRCodeUtils;
import dev.eidentification.bankid.client.utils.ResourceUtils;
import dev.eidentification.bankid.configuration.Configuration;
import dev.eidentification.bankid.configuration.Pkcs12;

final InputStream pkcs12Resource = ResourceUtils.tryInputStreamFrom("test.p12");
final InputStream caResource = ResourceUtils.tryInputStreamFrom("ca.test.crt");

final Configuration configuration = Configuration.builder()
    .baseURL(URL_TEST)
    .pkcs12(Pkcs12.of(pkcs12Resource, "qwerty123"))
    .certificate(caResource)
    .build();

final BankId bankId = BankId.of(configuration);

final AuthenticateResponse authenticateResponse = bankId.authenticate(
    AuthenticationRequest.builder()
        .endUserIp("IP_ADDRESS")
        .returnRisk(true)
        .web(Web.builder()
            .referringDomain("example.com")
            .userAgent("USER_AGENT")
            .deviceIdentifier("DEVICE_IDENTIFIER")
            .build())
        .build());
final Instant orderTime = Instant.now();

// Show a new QR code every second
final String qrCode = QRCodeUtils.qrCode(
    authenticateResponse.getQrStartToken(), authenticateResponse.getQrStartSecret(), orderTime);

// Collect every other second until the order is complete or failed
final CollectResponse collectResponse = bankId.collect(new CollectRequest(authenticateResponse.getOrderRef()));

if (collectResponse.getStatus() == Status.COMPLETE) {
    final String personalNumber = collectResponse.getCompletionData().user().personalNumber();
}
```

## License

[MIT](./LICENSE)
