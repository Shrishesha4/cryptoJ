package cryptoj;

import javax.crypto.SecretKey;

import static org.junit.jupiter.api.Assertions.assertEquals;
import org.junit.jupiter.api.Test;

import cryptoj.crypto.symmetric.TripleDesUtil;

public class TripleDesUtilTest {
    @Test
    void encryptDecrypt() throws Exception {
        SecretKey key = TripleDesUtil.generateKey();
        String plaintext = "TripleDes Test";
        String ct = TripleDesUtil.encrypt(key, plaintext);
        String pt = TripleDesUtil.decrypt(key, ct);
        assertEquals(plaintext, pt);
    }
}
