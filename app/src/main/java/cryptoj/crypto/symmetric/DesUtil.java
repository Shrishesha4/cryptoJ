package cryptoj.crypto.symmetric;

import java.security.SecureRandom;
import java.util.Base64;

import javax.crypto.Cipher;
import javax.crypto.KeyGenerator;
import javax.crypto.SecretKey;
import javax.crypto.spec.IvParameterSpec;
import javax.crypto.spec.SecretKeySpec;

/**
 * DES (Data Encryption Standard) utility.
 * DES is a 64-bit block cipher with 56-bit key (deprecated due to small key size).
 * Uses CBC mode with PKCS5 padding for compatibility.
 * NOTE: DES is DEPRECATED. Use AES instead. This is for educational purposes only.
 */
public class DesUtil {
    private static final int IV_SIZE = 8; // 64 bits for DES block size
    private static final String CIPHER_MODE = "DES/CBC/PKCS5Padding";

    public static SecretKey generateKey() throws Exception {
        KeyGenerator kg = KeyGenerator.getInstance("DES");
        kg.init(56); // DES uses 56-bit keys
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
        return new SecretKeySpec(decoded, 0, decoded.length, "DES");
    }
}
