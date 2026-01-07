package cryptoj;

import static org.hamcrest.Matchers.containsString;
import static org.hamcrest.Matchers.emptyString;
import static org.hamcrest.Matchers.is;
import static org.hamcrest.Matchers.not;
import static org.hamcrest.Matchers.notNullValue;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.web.servlet.MockMvc;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.content;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;


@SpringBootTest(classes = cryptoj.web.WebApplication.class)
@AutoConfigureMockMvc
public class CryptoControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @Test
    void testPing() throws Exception {
        mockMvc.perform(get("/api/ping"))
            .andExpect(status().isOk())
            .andExpect(content().string("ok"));
    }

    @SuppressWarnings("null")
    @Test
    void testGenerateAes() throws Exception {
        mockMvc.perform(post("/api/aes/generate").param("bits", "128"))
            .andExpect(status().isOk())
            .andExpect(jsonPath("$.key", notNullValue()))
            .andExpect(jsonPath("$.key", not(emptyString())));
    }

    @SuppressWarnings("null")
    @Test
    void testGenerateAesInvalidBits() throws Exception {
        mockMvc.perform(post("/api/aes/generate").param("bits", "512"))
            .andExpect(status().isBadRequest())
            .andExpect(jsonPath("$.error", containsString("128, 192, or 256")));
    }

    @SuppressWarnings("null")
    @Test
    void testAesEncryptDecrypt() throws Exception {
        // Generate key
        String keyResponse = mockMvc.perform(post("/api/aes/generate").param("bits", "128"))
            .andExpect(status().isOk())
            .andReturn()
            .getResponse()
            .getContentAsString();
        
        String key = extractJsonValue(keyResponse, "key");

        // Encrypt
        String encResponse = mockMvc.perform(post("/api/aes/encrypt")
            .param("key", key)
            .param("plaintext", "hello world"))
            .andExpect(status().isOk())
            .andExpect(jsonPath("$.ciphertext", notNullValue()))
            .andReturn()
            .getResponse()
            .getContentAsString();
        
        String ciphertext = extractJsonValue(encResponse, "ciphertext");

        // Decrypt
        mockMvc.perform(post("/api/aes/decrypt")
            .param("key", key)
            .param("ciphertext", ciphertext))
            .andExpect(status().isOk())
            .andExpect(jsonPath("$.plaintext", is("hello world")));
    }

    @SuppressWarnings("null")
    @Test
    void testAesEncryptEmptyKey() throws Exception {
        mockMvc.perform(post("/api/aes/encrypt")
            .param("key", "")
            .param("plaintext", "hello"))
            .andExpect(status().isBadRequest())
            .andExpect(jsonPath("$.error", containsString("Key cannot be empty")));
    }

    @SuppressWarnings("null")
    @Test
    void testGenerateRsa() throws Exception {
        mockMvc.perform(post("/api/rsa/generate").param("bits", "2048"))
            .andExpect(status().isOk())
            .andExpect(jsonPath("$.public", notNullValue()))
            .andExpect(jsonPath("$.private", notNullValue()));
    }

    @SuppressWarnings("null")
    @Test
    void testGenerateRsaInvalidBits() throws Exception {
        mockMvc.perform(post("/api/rsa/generate").param("bits", "1024"))
            .andExpect(status().isBadRequest())
            .andExpect(jsonPath("$.error", containsString("at least 2048")));
    }

    @SuppressWarnings("null")
    @Test
    void testRsaEncryptDecrypt() throws Exception {
        // Generate keypair
        String keyResponse = mockMvc.perform(post("/api/rsa/generate").param("bits", "2048"))
            .andExpect(status().isOk())
            .andReturn()
            .getResponse()
            .getContentAsString();
        
        String publicKey = extractJsonValue(keyResponse, "public");
        String privateKey = extractJsonValue(keyResponse, "private");

        // Encrypt
        String encResponse = mockMvc.perform(post("/api/rsa/encrypt")
            .param("publicKey", publicKey)
            .param("plaintext", "secret"))
            .andExpect(status().isOk())
            .andExpect(jsonPath("$.ciphertext", notNullValue()))
            .andReturn()
            .getResponse()
            .getContentAsString();
        
        String ciphertext = extractJsonValue(encResponse, "ciphertext");

        // Decrypt
        mockMvc.perform(post("/api/rsa/decrypt")
            .param("privateKey", privateKey)
            .param("ciphertext", ciphertext))
            .andExpect(status().isOk())
            .andExpect(jsonPath("$.plaintext", is("secret")));
    }

    @SuppressWarnings("null")
    @Test
    void testHash() throws Exception {
        mockMvc.perform(post("/api/hash").param("text", "hello"))
            .andExpect(status().isOk())
            .andExpect(jsonPath("$.sha256", is("2cf24dba5fb0a30e26e83b2ac5b9e29e1b161e5c1fa7425e73043362938b9824")));
    }

    @SuppressWarnings("null")
    @Test
    void testHashEmpty() throws Exception {
        mockMvc.perform(post("/api/hash").param("text", ""))
            .andExpect(status().isBadRequest())
            .andExpect(jsonPath("$.error", containsString("cannot be empty")));
    }

    private String extractJsonValue(String json, String key) {
        String pattern = "\"" + key + "\":\"";
        int start = json.indexOf(pattern);
        if (start == -1) return null;
        start += pattern.length();
        int end = json.indexOf("\"", start);
        return json.substring(start, end);
    }
}
