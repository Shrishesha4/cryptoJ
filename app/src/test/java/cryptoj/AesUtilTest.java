package cryptoj;

import javax.crypto.SecretKey;

import static org.junit.jupiter.api.Assertions.assertEquals;
import org.junit.jupiter.api.Test;

import cryptoj.crypto.symmetric.AesUtil;

public class AesUtilTest {
    @Test
    void encryptDecrypt() throws Exception {
        SecretKey key = AesUtil.generateKey(256);
        String plaintext = "the quick brown fox";
        String ct = AesUtil.encrypt(key, plaintext);
        String pt = AesUtil.decrypt(key, ct);
        assertEquals(plaintext, pt);
    }
}
