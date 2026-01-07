package cryptoj;

import javax.crypto.SecretKey;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import org.junit.jupiter.api.Test;

import cryptoj.crypto.symmetric.BlowfishUtil;

public class BlowfishUtilTest {
    @Test
    void encryptDecrypt() throws Exception {
        SecretKey key = BlowfishUtil.generateKey(256);
        String plaintext = "Blowfish Test";
        String ct = BlowfishUtil.encrypt(key, plaintext);
        String pt = BlowfishUtil.decrypt(key, ct);
        assertEquals(plaintext, pt);
    }

    @Test
    void invalidKeySize() {
        IllegalArgumentException thrown = assertThrows(IllegalArgumentException.class, () -> {
            BlowfishUtil.generateKey(16); // Too small
        });
        assertEquals("Blowfish key size must be between 32 and 448 bits", thrown.getMessage());
    }
}
