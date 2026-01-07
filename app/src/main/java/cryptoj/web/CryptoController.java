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

@RestController
@RequestMapping("/api")
public class CryptoController {

    @GetMapping("/ping")
    public String ping() { return "ok"; }

    @PostMapping("/aes/generate")
    public Map<String,String> generateAes(@RequestParam(defaultValue = "128") int bits) throws Exception {
        SecretKey key = AesUtil.generateKey(bits);
        return Map.of("key", AesUtil.keyToBase64(key));
    }

    @PostMapping("/aes/encrypt")
    public Map<String,String> aesEncrypt(@RequestParam String key, @RequestParam String plaintext) throws Exception {
        SecretKey sk = AesUtil.base64ToKey(key);
        String ct = AesUtil.encrypt(sk, plaintext);
        return Map.of("ciphertext", ct);
    }

    @PostMapping("/aes/decrypt")
    public Map<String,String> aesDecrypt(@RequestParam String key, @RequestParam String ciphertext) throws Exception {
        SecretKey sk = AesUtil.base64ToKey(key);
        String pt = AesUtil.decrypt(sk, ciphertext);
        return Map.of("plaintext", pt);
    }

    @PostMapping("/rsa/generate")
    public Map<String,String> generateRsa(@RequestParam(defaultValue = "2048") int bits) throws Exception {
        var kp = RsaUtil.generate(bits);
        return Map.of("public", RsaUtil.publicKeyToBase64(kp.getPublic()), "private", RsaUtil.privateKeyToBase64(kp.getPrivate()));
    }

    @PostMapping("/rsa/encrypt")
    public Map<String,String> rsaEncrypt(@RequestParam String publicKey, @RequestParam String plaintext) throws Exception {
        var pk = RsaUtil.publicKeyFromBase64(publicKey);
        return Map.of("ciphertext", RsaUtil.encrypt(pk, plaintext));
    }

    @PostMapping("/rsa/decrypt")
    public Map<String,String> rsaDecrypt(@RequestParam String privateKey, @RequestParam String ciphertext) throws Exception {
        var sk = RsaUtil.privateKeyFromBase64(privateKey);
        return Map.of("plaintext", RsaUtil.decrypt(sk, ciphertext));
    }

    @PostMapping("/hash")
    public Map<String,String> hash(@RequestParam String text) throws Exception {
        return Map.of("sha256", HashUtil.sha256(text));
    }
}
