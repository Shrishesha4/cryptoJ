package cryptoj.crypto.hash;

import java.security.MessageDigest;
import java.util.HexFormat;

/**
 * Simple SHA-256 helper used for learning.
 */
public class HashUtil {
    public static String sha256(String input) throws Exception {
        MessageDigest md = MessageDigest.getInstance("SHA-256");
        byte[] d = md.digest(input.getBytes());
        return HexFormat.of().formatHex(d);
    }
}
