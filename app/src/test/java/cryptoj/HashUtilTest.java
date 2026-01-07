package cryptoj;

import static org.junit.jupiter.api.Assertions.assertEquals;
import org.junit.jupiter.api.Test;

import cryptoj.crypto.hash.HashUtil;

public class HashUtilTest {
    @Test
    void sha256Empty() throws Exception {
        assertEquals("e3b0c44298fc1c149afbf4c8996fb92427ae41e4649b934ca495991b7852b855", HashUtil.sha256(""));
    }

    @Test
    void sha256Hello() throws Exception {
        assertEquals("2cf24dba5fb0a30e26e83b2ac5b9e29e1b161e5c1fa7425e73043362938b9824", HashUtil.sha256("hello"));
    }
}
