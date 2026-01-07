package cryptoj.crypto.asymmetric;

import java.security.KeyPair;

/**
 * Small interface for asymmetric operations used in the project.
 */
public interface AsymmetricCipher {
    KeyPair generate(int bits) throws Exception;
}
