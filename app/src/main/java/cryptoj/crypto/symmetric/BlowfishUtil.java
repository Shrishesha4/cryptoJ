package cryptoj.crypto.symmetric;

import java.security.SecureRandom;
import java.util.Base64;

import javax.crypto.Cipher;
import javax.crypto.KeyGenerator;
import javax.crypto.SecretKey;
import javax.crypto.spec.IvParameterSpec;
import javax.crypto.spec.SecretKeySpec;

/**
 * Blowfish utility.
 * Blowfish is a 64-bit block cipher with variable key size (32-448 bits).
 * Fast encryption, good for applications needing moderate security.
 * NOTE: 64-bit block size makes it unsuitable for large files. Use AES for new projects.
 * This is included for educational purposes and legacy system compatibility.
 */
public class BlowfishUtil {
    private static final int IV_SIZE = 8; // 64 bits for Blowfish block size
    private static final String CIPHER_MODE = "Blowfish/CBC/PKCS5Padding";

    public static SecretKey generateKey(int keyBits) throws Exception {
        if (keyBits < 32 || keyBits > 448) {
            throw new IllegalArgumentException("Blowfish key size must be between 32 and 448 bits");
        }
        KeyGenerator kg = KeyGenerator.getInstance("Blowfish");
        kg.init(keyBits);
        return kg.generateKey();
    }

    public static SecretKey generateKey() throws Exception {
        return generateKey(256); // Default 256-bit key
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
        return new SecretKeySpec(decoded, 0, decoded.length, "Blowfish");
    }
}
