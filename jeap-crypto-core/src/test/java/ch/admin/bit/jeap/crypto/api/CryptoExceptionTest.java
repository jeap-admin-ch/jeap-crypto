package ch.admin.bit.jeap.crypto.api;

import org.junit.jupiter.api.Test;

import static java.nio.charset.StandardCharsets.UTF_8;
import static org.assertj.core.api.Assertions.assertThat;

class CryptoExceptionTest {

    @Test
    void badKeyReferenceType_doesNotContainKeyLocation() {
        assertThat(CryptoException.badKeyReferenceType("my\nkey", "vault"))
                .hasMessage("Key location has the wrong type/prefix for vault");
    }

    @Test
    void unknownProviderId_doesNotContainProviderId() {
        assertThat(CryptoException.unknownProviderId("my\nprovider".getBytes(UTF_8)))
                .hasMessage("Key provider is unknown");
    }
}
