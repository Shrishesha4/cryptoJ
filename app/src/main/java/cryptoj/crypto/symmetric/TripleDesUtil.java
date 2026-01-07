package cryptoj.crypto.symmetric;

import javax.crypto.Cipher;
import javax.crypto.KeyGenerator;
import javax.crypto.SecretKey;
import javax.crypto.spec.SecretKeySpec;
import javax.crypto.spec.IvParameterSpec;
import java.security.SecureRandom;
import java.util.Base64;

/**
 * Triple DES (3DES/TDEA) utility.
 * Triple DES applies DES encryption three times with three keys (or two keys with repeated first key).
 * Block size: 64 bits, Key size: 168 bits (3 x 56-bit DES keys).
 * More secure than DES but slower than AES. Still used in legacy systems.
 * NOTE: Triple DES is DEPRECATED. Use AES instead. This is for educational purposes only.
 */
public class TripleDesUtil {
    private static final int IV_SIZE = 8; // 64 bits for DES block size
    private static final String CIPHER_MODE = "DESede/CBC/PKCS5Padding";

    public static SecretKey generateKey() throws Exception {
        KeyGenerator kg = KeyGenerator.getInstance("DESede");
        kg.init(168); // Triple DES uses 168-bit keys (3 x 56-bit DES keys)
        return kg.generateKey();
    }

    public static String encrypt(SecretKey key, String plaintext) throws Exception {
        byte[] iv = new byte[IV_SIZE];
        SecureRandom sr = new SecureRandom();
        sr.nextBytes(iv);
        
        IvParameterSpec ivSpec = new IvParameterSpec(iv);
        Cipher c = Cipher.getInstance(CIPHER_MODE);
        c.init(Cipher.ENCRYPT_MODE, key, ivSpec);
        byte[] ct = c.doFinal(plaintext.getBytes());
        
        byte[] out = new byte[iv.length + ct.length];
        System.arraycopy(iv, 0, out, 0, iv.length);
        System.arraycopy(ct, 0, out, iv.length, ct.length);
        return Base64.getEncoder().encodeToString(out);
    }

    public static String decrypt(SecretKey key, String base64) throws Exception {
        byte[] data = Base64.getDecoder().decode(base64);
        byte[] iv = new byte[IV_SIZE];
        System.arraycopy(data, 0, iv, 0, IV_SIZE);
        byte[] ct = new byte[data.length - IV_SIZE];
        System.arraycopy(data, IV_SIZE, ct, 0, ct.length);
        
        IvParameterSpec ivSpec = new IvParameterSpec(iv);
        Cipher c = Cipher.getInstance(CIPHER_MODE);
        c.init(Cipher.DECRYPT_MODE, key, ivSpec);
        return new String(c.doFinal(ct));
    }

    public static String keyToBase64(SecretKey key) {
        return Base64.getEncoder().encodeToString(key.getEncoded());
    }

    public static SecretKey base64ToKey(String base64) {
        byte[] decoded = Base64.getDecoder().decode(base64);
        return new SecretKeySpec(decoded, 0, decoded.length, "DESede");
    }
}
