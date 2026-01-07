package cryptoj.web;

import java.util.Map;

import javax.crypto.SecretKey;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import cryptoj.crypto.asymmetric.RsaUtil;
import cryptoj.crypto.hash.HashUtil;
import cryptoj.crypto.symmetric.AesUtil;
import cryptoj.crypto.symmetric.BlowfishUtil;
import cryptoj.crypto.symmetric.DesUtil;
import cryptoj.crypto.symmetric.TripleDesUtil;

@RestController
@RequestMapping("/api")
public class CryptoController {

    @GetMapping("/ping")
    public String ping() { return "ok"; }

    @PostMapping("/aes/generate")
    public Map<String,String> generateAes(@RequestParam(defaultValue = "128") int bits) throws Exception {
        if (bits != 128 && bits != 192 && bits != 256) {
            throw new IllegalArgumentException("AES key size must be 128, 192, or 256 bits");
        }
        SecretKey key = AesUtil.generateKey(bits);
        return Map.of("key", AesUtil.keyToBase64(key));
    }

    @PostMapping("/aes/encrypt")
    public Map<String,String> aesEncrypt(@RequestParam String key, @RequestParam String plaintext) throws Exception {
        if (key == null || key.trim().isEmpty()) {
            throw new IllegalArgumentException("Key cannot be empty");
        }
        if (plaintext == null || plaintext.isEmpty()) {
            throw new IllegalArgumentException("Plaintext cannot be empty");
        }
        SecretKey sk = AesUtil.base64ToKey(key);
        String ct = AesUtil.encrypt(sk, plaintext);
        return Map.of("ciphertext", ct);
    }

    @PostMapping("/aes/decrypt")
    public Map<String,String> aesDecrypt(@RequestParam String key, @RequestParam String ciphertext) throws Exception {
        if (key == null || key.trim().isEmpty()) {
            throw new IllegalArgumentException("Key cannot be empty");
        }
        if (ciphertext == null || ciphertext.trim().isEmpty()) {
            throw new IllegalArgumentException("Ciphertext cannot be empty");
        }
        SecretKey sk = AesUtil.base64ToKey(key);
        String pt = AesUtil.decrypt(sk, ciphertext);
        return Map.of("plaintext", pt);
    }

    @PostMapping("/rsa/generate")
    public Map<String,String> generateRsa(@RequestParam(defaultValue = "2048") int bits) throws Exception {
        if (bits < 2048) {
            throw new IllegalArgumentException("RSA key size must be at least 2048 bits");
        }
        var kp = RsaUtil.generate(bits);
        return Map.of("public", RsaUtil.publicKeyToBase64(kp.getPublic()), "private", RsaUtil.privateKeyToBase64(kp.getPrivate()));
    }

    @PostMapping("/rsa/encrypt")
    public Map<String,String> rsaEncrypt(@RequestParam String publicKey, @RequestParam String plaintext) throws Exception {
        if (publicKey == null || publicKey.trim().isEmpty()) {
            throw new IllegalArgumentException("Public key cannot be empty");
        }
        if (plaintext == null || plaintext.isEmpty()) {
            throw new IllegalArgumentException("Plaintext cannot be empty");
        }
        var pk = RsaUtil.publicKeyFromBase64(publicKey);
        return Map.of("ciphertext", RsaUtil.encrypt(pk, plaintext));
    }

    @PostMapping("/rsa/decrypt")
    public Map<String,String> rsaDecrypt(@RequestParam String privateKey, @RequestParam String ciphertext) throws Exception {
        if (privateKey == null || privateKey.trim().isEmpty()) {
            throw new IllegalArgumentException("Private key cannot be empty");
        }
        if (ciphertext == null || ciphertext.trim().isEmpty()) {
            throw new IllegalArgumentException("Ciphertext cannot be empty");
        }
        var sk = RsaUtil.privateKeyFromBase64(privateKey);
        return Map.of("plaintext", RsaUtil.decrypt(sk, ciphertext));
    }

    @PostMapping("/hash")
    public Map<String,String> hash(@RequestParam String text) throws Exception {
        if (text == null || text.isEmpty()) {
            throw new IllegalArgumentException("Text cannot be empty");
        }
        return Map.of("sha256", HashUtil.sha256(text));
    }

    // DES endpoints (deprecated, for educational purposes)
    @PostMapping("/des/generate")
    public Map<String,String> generateDes() throws Exception {
        SecretKey key = DesUtil.generateKey();
        return Map.of("key", DesUtil.keyToBase64(key));
    }

    @PostMapping("/des/encrypt")
    public Map<String,String> desEncrypt(@RequestParam String key, @RequestParam String plaintext) throws Exception {
        if (key == null || key.trim().isEmpty()) {
            throw new IllegalArgumentException("Key cannot be empty");
        }
        if (plaintext == null || plaintext.isEmpty()) {
            throw new IllegalArgumentException("Plaintext cannot be empty");
        }
        SecretKey sk = DesUtil.base64ToKey(key);
        String ct = DesUtil.encrypt(sk, plaintext);
        return Map.of("ciphertext", ct);
    }

    @PostMapping("/des/decrypt")
    public Map<String,String> desDecrypt(@RequestParam String key, @RequestParam String ciphertext) throws Exception {
        if (key == null || key.trim().isEmpty()) {
            throw new IllegalArgumentException("Key cannot be empty");
        }
        if (ciphertext == null || ciphertext.trim().isEmpty()) {
            throw new IllegalArgumentException("Ciphertext cannot be empty");
        }
        SecretKey sk = DesUtil.base64ToKey(key);
        String pt = DesUtil.decrypt(sk, ciphertext);
        return Map.of("plaintext", pt);
    }

    // Triple DES endpoints (deprecated, for educational purposes)
    @PostMapping("/des3/generate")
    public Map<String,String> generateDes3() throws Exception {
        SecretKey key = TripleDesUtil.generateKey();
        return Map.of("key", TripleDesUtil.keyToBase64(key));
    }

    @PostMapping("/des3/encrypt")
    public Map<String,String> des3Encrypt(@RequestParam String key, @RequestParam String plaintext) throws Exception {
        if (key == null || key.trim().isEmpty()) {
            throw new IllegalArgumentException("Key cannot be empty");
        }
        if (plaintext == null || plaintext.isEmpty()) {
            throw new IllegalArgumentException("Plaintext cannot be empty");
        }
        SecretKey sk = TripleDesUtil.base64ToKey(key);
        String ct = TripleDesUtil.encrypt(sk, plaintext);
        return Map.of("ciphertext", ct);
    }

    @PostMapping("/des3/decrypt")
    public Map<String,String> des3Decrypt(@RequestParam String key, @RequestParam String ciphertext) throws Exception {
        if (key == null || key.trim().isEmpty()) {
            throw new IllegalArgumentException("Key cannot be empty");
        }
        if (ciphertext == null || ciphertext.trim().isEmpty()) {
            throw new IllegalArgumentException("Ciphertext cannot be empty");
        }
        SecretKey sk = TripleDesUtil.base64ToKey(key);
        String pt = TripleDesUtil.decrypt(sk, ciphertext);
        return Map.of("plaintext", pt);
    }

    // Blowfish endpoints
    @PostMapping("/blowfish/generate")
    public Map<String,String> generateBlowfish(@RequestParam(defaultValue = "256") int bits) throws Exception {
        if (bits < 32 || bits > 448) {
            throw new IllegalArgumentException("Blowfish key size must be between 32 and 448 bits");
        }
        SecretKey key = BlowfishUtil.generateKey(bits);
        return Map.of("key", BlowfishUtil.keyToBase64(key));
    }

    @PostMapping("/blowfish/encrypt")
    public Map<String,String> blowfishEncrypt(@RequestParam String key, @RequestParam String plaintext) throws Exception {
        if (key == null || key.trim().isEmpty()) {
            throw new IllegalArgumentException("Key cannot be empty");
        }
        if (plaintext == null || plaintext.isEmpty()) {
            throw new IllegalArgumentException("Plaintext cannot be empty");
        }
        SecretKey sk = BlowfishUtil.base64ToKey(key);
        String ct = BlowfishUtil.encrypt(sk, plaintext);
        return Map.of("ciphertext", ct);
    }

    @PostMapping("/blowfish/decrypt")
    public Map<String,String> blowfishDecrypt(@RequestParam String key, @RequestParam String ciphertext) throws Exception {
        if (key == null || key.trim().isEmpty()) {
            throw new IllegalArgumentException("Key cannot be empty");
        }
        if (ciphertext == null || ciphertext.trim().isEmpty()) {
            throw new IllegalArgumentException("Ciphertext cannot be empty");
        }
        SecretKey sk = BlowfishUtil.base64ToKey(key);
        String pt = BlowfishUtil.decrypt(sk, ciphertext);
        return Map.of("plaintext", pt);
    }
}
