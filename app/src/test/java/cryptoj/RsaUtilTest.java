package cryptoj;

import java.security.KeyPair;

import static org.junit.jupiter.api.Assertions.assertEquals;
import org.junit.jupiter.api.Test;

import cryptoj.crypto.asymmetric.RsaUtil;

public class RsaUtilTest {
    @Test
    void encryptDecrypt() throws Exception {
        KeyPair kp = RsaUtil.generate(2048);
        String plain = "hello rsa";
        String enc = RsaUtil.encrypt(kp.getPublic(), plain);
        String dec = RsaUtil.decrypt(kp.getPrivate(), enc);
        assertEquals(plain, dec);
    }
}
