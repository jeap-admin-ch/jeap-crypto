package ch.admin.bit.jeap.crypto.vault.keymanagement;

import ch.admin.bit.jeap.crypto.api.CryptoException;
import ch.admin.bit.jeap.crypto.api.KeyReference;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;
import org.junit.jupiter.params.provider.ValueSource;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

class VaultKeyLocationTest {

    @Test
    void from() {
        VaultKeyLocation vaultKeyLocation = VaultKeyLocation.fromKeyReference(new KeyReference("v:path:key-name"));

        assertThat(vaultKeyLocation.secretEnginePath())
                .isEqualTo("path");
        assertThat(vaultKeyLocation.keyName())
                .isEqualTo("key-name");
    }

    @Test
    void toKeyReference() {
        KeyReference keyReference = VaultKeyLocation.asKeyReference("path", "key-name");

        assertThat(keyReference.keyLocation())
                .isEqualTo("v:path:key-name");
    }

    @ParameterizedTest
    @CsvSource({
            "transit, key",
            "transit/jme, jme-crypto-example-database-key",
            "otherapp/transit, my.key_1",
            "transit/my-app_1.x, KEY-2"
    })
    void fromKeyReference_validReference(String secretEnginePath, String keyName) {
        KeyReference keyReference = VaultKeyLocation.asKeyReference(secretEnginePath, keyName);

        assertThat(VaultKeyLocation.fromKeyReference(keyReference))
                .isEqualTo(new VaultKeyLocation(secretEnginePath, keyName));
    }

    @ParameterizedTest
    @ValueSource(strings = {"", "/", "//transit", "///transit", "transit/", "transit//jme", ".", "..", "transit/./jme", "transit/../jme",
            "transit?", "transit#", "transit%2Fjme", "{transit}", "transit\\jme", "transit jme", "transit\n", "transit@jme", "tränsit"})
    void fromKeyReference_invalidSecretEnginePath(String secretEnginePath) {
        assertInvalid("v:" + secretEnginePath + ":key");
    }

    @ParameterizedTest
    @ValueSource(strings = {"", ".", "..", "/key", "my/key", "../key", "key?", "key#", "%6Bey", "{key}", "my\\key", "my key",
            "key\n", "my:key", "kéy"})
    void fromKeyReference_invalidKeyName(String keyName) {
        assertInvalid("v:transit/jme:" + keyName);
    }

    @Test
    void fromKeyReference_removesSingleLeadingSlash() {
        KeyReference keyReference = new KeyReference("v:/transit/jme:key");

        assertThat(VaultKeyLocation.fromKeyReference(keyReference))
                .isEqualTo(new VaultKeyLocation("transit/jme", "key"));
    }

    @Test
    void asKeyReference_removesSingleLeadingSlash() {
        assertThat(VaultKeyLocation.asKeyReference("/transit/jme", "key"))
                .isEqualTo(VaultKeyLocation.asKeyReference("transit/jme", "key"))
                .isEqualTo(new KeyReference("v:transit/jme:key"));
    }

    @ParameterizedTest
    @CsvSource(nullValues = "null", value = {
            "null, key",
            "transit/jme, null",
            "//transit, key",
            "transit jme, key",
            "transit/jme, my/key"
    })
    void asKeyReference_invalid(String secretEnginePath, String keyName) {
        assertThatThrownBy(() -> VaultKeyLocation.asKeyReference(secretEnginePath, keyName))
                .isInstanceOf(CryptoException.class)
                .hasMessageContaining("not a valid reference");
    }

    @Test
    void fromKeyReference_missingKeyName() {
        assertInvalid("v:transit");
    }

    @Test
    void fromKeyReference_maxLength() {
        String maxLengthName = "a".repeat(512);

        assertThat(VaultKeyLocation.fromKeyReference(new KeyReference("v:" + maxLengthName + ":" + maxLengthName)))
                .isEqualTo(new VaultKeyLocation(maxLengthName, maxLengthName));
        assertInvalid("v:" + maxLengthName + "a:key");
        assertInvalid("v:transit:" + maxLengthName + "a");
        assertInvalid("v:" + "a/".repeat(500_000) + "a:key");
    }

    private static void assertInvalid(String keyLocation) {
        KeyReference keyReference = new KeyReference(keyLocation);
        assertThatThrownBy(() -> VaultKeyLocation.fromKeyReference(keyReference))
                .isInstanceOf(CryptoException.class)
                .hasMessageContaining("not a valid reference");
    }
}
