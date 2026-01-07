package cryptoj.ui.cli;

import java.security.KeyPair;

import javax.crypto.SecretKey;

import cryptoj.crypto.asymmetric.RsaUtil;
import cryptoj.crypto.hash.HashUtil;
import cryptoj.crypto.symmetric.AesUtil;

/**
 * Small CLI demo for trying out utilities from the terminal.
 */
public class CliDemo {
    public static void main(String[] args) throws Exception {
        System.out.println("=== CryptoJ CLI Demo ===");

        System.out.println("-- AES demo --");
        SecretKey aesKey = AesUtil.generateKey(128);
        String aesKeyB64 = AesUtil.keyToBase64(aesKey);
        String plain = "The quick brown fox";
        String ct = AesUtil.encrypt(aesKey, plain);
        String pt = AesUtil.decrypt(aesKey, ct);
        System.out.println("AES key (base64): " + aesKeyB64);
        System.out.println("Plain: " + plain);
        System.out.println("Ciphertext: " + ct);
        System.out.println("Decrypted: " + pt);

        System.out.println("\n-- RSA demo --");
        KeyPair kp = RsaUtil.generate(2048);
        String pub = RsaUtil.publicKeyToBase64(kp.getPublic());
        String priv = RsaUtil.privateKeyToBase64(kp.getPrivate());
        String renc = RsaUtil.encrypt(kp.getPublic(), "hello rsa");
        String rdec = RsaUtil.decrypt(kp.getPrivate(), renc);
        System.out.println("RSA pub: " + pub);
        System.out.println("RSA priv: " + priv);
        System.out.println("RSA enc: " + renc + " -> " + rdec);

        System.out.println("\n-- Hash demo --");
        System.out.println("SHA-256(hello): " + HashUtil.sha256("hello"));
    }
}
