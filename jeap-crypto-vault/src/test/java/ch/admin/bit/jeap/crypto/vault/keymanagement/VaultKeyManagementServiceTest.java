package ch.admin.bit.jeap.crypto.vault.keymanagement;

import ch.admin.bit.jeap.crypto.api.CryptoException;
import ch.admin.bit.jeap.crypto.api.KeyReference;
import ch.admin.bit.jeap.crypto.internal.core.keymanagement.CryptoMetricsService;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.ValueSource;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.vault.core.VaultOperations;

import static org.assertj.core.api.Assertions.assertThatThrownBy;
import static org.mockito.Mockito.verifyNoInteractions;

@ExtendWith(MockitoExtension.class)
class VaultKeyManagementServiceTest {

    private static final KeyReference INVALID_KEY_REFERENCE = new KeyReference("v://transit:key");

    @Mock
    private VaultOperations vaultOperations;

    @Mock
    private CryptoMetricsService cryptoMetricsService;

    @InjectMocks
    private VaultKeyManagementService vaultKeyManagementService;

    @Test
    void decryptDataKey_invalidKeyReference() {
        VaultEncryptedDataKey dataKey = new VaultEncryptedDataKey(new byte[60], INVALID_KEY_REFERENCE, 1);

        assertThatThrownBy(() -> vaultKeyManagementService.decryptDataKey(INVALID_KEY_REFERENCE, dataKey))
                .isInstanceOf(CryptoException.class);

        verifyNoInteractions(vaultOperations, cryptoMetricsService);
    }

    @ParameterizedTest
    @ValueSource(strings = {"v:transit:my\nkey", "v:my\ntransit:key", "v:my\nkey", "my\nkey"})
    void decryptDataKey_invalidKeyReferenceIsNotPartOfTheMessage(String keyLocation) {
        KeyReference keyReference = new KeyReference(keyLocation);
        VaultEncryptedDataKey dataKey = new VaultEncryptedDataKey(new byte[60], keyReference, 1);

        assertThatThrownBy(() -> vaultKeyManagementService.decryptDataKey(keyReference, dataKey))
                .isInstanceOf(CryptoException.class)
                .hasNoCause()
                .message().doesNotContain("\n", "my");
    }

    @Test
    void getDataKey_invalidKeyReference() {
        assertThatThrownBy(() -> vaultKeyManagementService.getDataKey(INVALID_KEY_REFERENCE))
                .isInstanceOf(CryptoException.class);

        verifyNoInteractions(vaultOperations, cryptoMetricsService);
    }
}
