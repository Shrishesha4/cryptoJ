package cryptoj;

import javax.crypto.SecretKey;

import static org.junit.jupiter.api.Assertions.assertEquals;
import org.junit.jupiter.api.Test;

import cryptoj.crypto.symmetric.DesUtil;

public class DesUtilTest {
    @Test
    void encryptDecrypt() throws Exception {
        SecretKey key = DesUtil.generateKey();
        String plaintext = "Des Test";
        String ct = DesUtil.encrypt(key, plaintext);
        String pt = DesUtil.decrypt(key, ct);
        assertEquals(plaintext, pt);
    }
}
