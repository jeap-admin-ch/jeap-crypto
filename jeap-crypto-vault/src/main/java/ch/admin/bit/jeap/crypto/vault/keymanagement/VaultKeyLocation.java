package ch.admin.bit.jeap.crypto.vault.keymanagement;

import ch.admin.bit.jeap.crypto.api.CryptoException;
import ch.admin.bit.jeap.crypto.api.KeyReference;

/**
 * Location of a wrapping key in a Vault transit secrets engine.
 *
 * @param secretEnginePath One or more path segments separated by a single slash. A single leading slash is removed.
 * @param keyName          A single path segment
 */
public record VaultKeyLocation(String secretEnginePath, String keyName) {

    private static final String VAULT_KEY_LOCATION_PREFIX = "v:";
    private static final int MAX_LENGTH = 512;

    public VaultKeyLocation {
        if (secretEnginePath == null || keyName == null) {
            throw CryptoException.invalidKeyReference("vault");
        }
        if (secretEnginePath.startsWith("/")) {
            secretEnginePath = secretEnginePath.substring(1);
        }
        if (!isValidPath(secretEnginePath) || !isValidSegment(keyName)) {
            throw CryptoException.invalidKeyReference("vault");
        }
    }

    static VaultKeyLocation fromKeyReference(KeyReference keyReference) {
        String keyLocation = keyReference.keyLocation();
        if (!keyLocation.startsWith(VAULT_KEY_LOCATION_PREFIX)) {
            throw CryptoException.badKeyReferenceType(keyLocation, "vault");
        }
        int delimiter = keyLocation.indexOf(":", VAULT_KEY_LOCATION_PREFIX.length());
        if (delimiter < 0) {
            throw CryptoException.invalidKeyReference("vault");
        }
        String keyPath = keyLocation.substring(VAULT_KEY_LOCATION_PREFIX.length(), delimiter);
        String keyName = keyLocation.substring(delimiter + 1);
        return new VaultKeyLocation(keyPath, keyName);
    }

    public static KeyReference asKeyReference(String secretEnginePath, String keyName) {
        VaultKeyLocation location = new VaultKeyLocation(secretEnginePath, keyName);
        return new KeyReference(VAULT_KEY_LOCATION_PREFIX + location.secretEnginePath() + ":" + location.keyName());
    }

    private static boolean isValidPath(String path) {
        if (path.length() > MAX_LENGTH) {
            return false;
        }
        // The limit -1 keeps empty segments, which are not valid (e.g. for a double or trailing slash)
        for (String segment : path.split("/", -1)) {
            if (!isValidSegment(segment)) {
                return false;
            }
        }
        return true;
    }

    private static boolean isValidSegment(String segment) {
        return !segment.isEmpty()
                && segment.length() <= MAX_LENGTH
                && !segment.equals(".")
                && !segment.equals("..")
                && segment.chars().allMatch(VaultKeyLocation::isAllowedCharacter);
    }

    private static boolean isAllowedCharacter(int c) {
        return (c >= 'a' && c <= 'z') || (c >= 'A' && c <= 'Z') || (c >= '0' && c <= '9')
                || c == '_' || c == '-' || c == '.';
    }
}
