package cryptoj.crypto.symmetric;

import javax.crypto.SecretKey;

/**
 * Simple interface for symmetric ciphers used in the learning project.
 */
public interface SymmetricCipher {
    SecretKey generateKey(int bits) throws Exception;
    String encrypt(SecretKey key, String plaintext) throws Exception;
    String decrypt(SecretKey key, String ciphertextBase64) throws Exception;
}
