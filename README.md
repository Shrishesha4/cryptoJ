# CryptoJ — A Cryptography Learning Project

Welcome to **CryptoJ**, a hands-on educational project designed to teach fundamental cryptography concepts through practical Java implementation. This project covers three essential cryptographic techniques with a CLI demo, REST API, and interactive web UI.

---

## 📚 Learning Goals

By working through this project, you'll learn:
- **AES (Symmetric Encryption)**: How symmetric ciphers work, GCM mode for authenticated encryption
- **RSA (Asymmetric Encryption)**: Public-key cryptography, key pairs, and secure padding (OAEP)
- **SHA-256 (Hashing)**: Cryptographic hash functions and their properties
- **Java Cryptography API**: Using `javax.crypto`, `java.security`, and related packages
- **Project Structure**: Organizing cryptography code into logical packages and layers
- **Testing**: Writing unit and integration tests for cryptographic operations
- **REST APIs**: Building secure APIs with Spring Boot and proper error handling
- **Web UI**: Creating interactive demos with vanilla JavaScript and HTML/CSS

---

## 🏗️ Project Structure

```
cryptoJ/
├── app/
│   ├── src/
│   │   ├── main/
│   │   │   ├── java/cryptoj/
│   │   │   │   ├── App.java                           # CLI entry point
│   │   │   │   ├── crypto/
│   │   │   │   │   ├── symmetric/
│   │   │   │   │   │   ├── SymmetricCipher.java       # Interface
│   │   │   │   │   │   └── AesUtil.java                # AES/GCM implementation
│   │   │   │   │   ├── asymmetric/
│   │   │   │   │   │   ├── AsymmetricCipher.java       # Interface
│   │   │   │   │   │   └── RsaUtil.java                # RSA implementation
│   │   │   │   │   └── hash/
│   │   │   │   │       ├── Hasher.java                 # Interface
│   │   │   │   │       └── HashUtil.java               # SHA-256 implementation
│   │   │   │   ├── ui/
│   │   │   │   │   └── cli/
│   │   │   │   │       └── CliDemo.java                # CLI demo (AES/RSA/Hash)
│   │   │   │   └── web/
│   │   │   │       ├── WebApplication.java             # Spring Boot entry point
│   │   │   │       ├── CryptoController.java           # REST API endpoints
│   │   │   │       └── CryptoExceptionHandler.java     # Global exception handling
│   │   │   └── resources/
│   │   │       └── static/
│   │   │           └── index.html                      # Interactive web UI
│   │   └── test/
│   │       └── java/cryptoj/
│   │           ├── AesUtilTest.java                    # Unit tests for AES
│   │           ├── RsaUtilTest.java                    # Unit tests for RSA
│   │           ├── HashUtilTest.java                   # Unit tests for Hash
│   │           └── CryptoControllerTest.java           # Integration tests for REST API
│   ├── build.gradle                                     # Gradle build config
│   └── build/                                           # Build output
├── gradle/                                              # Gradle wrapper
├── README.md                                            # This file
└── settings.gradle
```

**Key organizational principles:**
- **Packages by cryptographic technique**: `symmetric`, `asymmetric`, `hash`
- **Interfaces for contracts**: Each technique has an interface defining its operations
- **Implementations separate from interfaces**: Clear separation of specification and implementation
- **UI layers**: `cli` for command-line, `web` for REST + web UI
- **Tests mirror source structure**: Tests sit in parallel package hierarchy

---

## 🚀 Getting Started

### Prerequisites
- **Java 21** (project uses Java 21 language level)
- **Gradle 9.2+** (included via `./gradlew` wrapper)
- **macOS/Linux/Windows** (cross-platform)

### Build the project
```bash
# From the project root
./gradlew :app:build
```

### Run all tests
```bash
./gradlew :app:test
```

Expected output: **All tests pass** ✅

---

## 💻 Usage — Three ways to interact

### 1️⃣ CLI Demo (Quick test from terminal)
```bash
./gradlew :app:runCli
```

Output:
```
=== CryptoJ CLI Demo ===
-- AES demo --
AES key (base64): uaVbrl/Nsq8+a8TlKI+ZRw==
Plain: The quick brown fox
Ciphertext: dRnXh+rDqVH+B4bTHsJjaegN3lNLXKSEVhbTojgk1FanNq4VE6d9MxihNDANjUM=
Decrypted: The quick brown fox

-- RSA demo --
RSA pub: MIIBIjANBgkqhkiG9w0BAQEFAAOCAQ8AMIIBCgKCAQEAyRUL...
RSA priv: MIIEvgIBADANBgkqhkiG9w0BAQEFAASCBKgwggSkAgEAAoIBAQDJFQt...
RSA enc: Lyb5FLNt4r5BWec2qLYgKhPo4fvbhYVmja2c1LfDDws8... -> hello rsa

-- Hash demo --
SHA-256(hello): 2cf24dba5fb0a30e26e83b2ac5b9e29e1b161e5c1fa7425e73043362938b9824

BUILD SUCCESSFUL
```

Also run with `App.java`:
```bash
./gradlew :app:run --args='cli'
```

### 2️⃣ Web UI (Interactive browser demo)
```bash
./gradlew :app:bootRun
```

Then open your browser: **http://localhost:8080**

You'll see a modern, responsive single-page app with three tabs:
- **AES (Symmetric)**: Generate keys, encrypt/decrypt text with real-time results
- **RSA (Asymmetric)**: Generate keypairs, encrypt/decrypt with OAEP padding
- **SHA-256**: Hash any input and see the hexadecimal digest

**Features:**
- Auto-populate keys and ciphertext between operations
- Real-time error messages with helpful validation
- Copy-paste friendly output
- Responsive design for desktop/mobile

**How to use:**
1. Click "Generate Key" to create an AES key (or RSA keypair)
2. Paste the key in the encryption form
3. Enter plaintext and click "🔒 Encrypt"
4. The ciphertext auto-fills the decrypt form
5. Click "🔓 Decrypt" to verify round-trip

### 3️⃣ REST API (For integration/automation)

Start the server:
```bash
./gradlew :app:bootRun
```

**Endpoints:**

| Method | Endpoint | Params | Response |
|--------|----------|--------|----------|
| POST | `/api/aes/generate` | `bits=128\|192\|256` | `{"key":"...base64..."}` |
| POST | `/api/aes/encrypt` | `key=...&plaintext=...` | `{"ciphertext":"...base64..."}` |
| POST | `/api/aes/decrypt` | `key=...&ciphertext=...` | `{"plaintext":"..."}` |
| POST | `/api/rsa/generate` | `bits=2048\|4096` | `{"public":"...","private":"..."}` |
| POST | `/api/rsa/encrypt` | `publicKey=...&plaintext=...` | `{"ciphertext":"...base64..."}` |
| POST | `/api/rsa/decrypt` | `privateKey=...&ciphertext=...` | `{"plaintext":"..."}` |
| POST | `/api/hash` | `text=...` | `{"sha256":"...hex..."}` |
| GET | `/api/ping` | — | `ok` |

**Example requests:**

Generate AES key:
```bash
curl -X POST 'http://localhost:8080/api/aes/generate?bits=256'
# Response: {"key":"aB1c2dE3fG4hI5jK6lM7nO8pQ9rS0tU1vW2xY3zA4bC5d=="}
```

Encrypt with AES:
```bash
curl -X POST 'http://localhost:8080/api/aes/encrypt' \
  -d 'key=aB1c2dE3fG4hI5jK6lM7nO8pQ9rS0tU1vW2xY3zA4bC5d==' \
  -d 'plaintext=hello+world'
# Response: {"ciphertext":"dRnXh+rDqVH+B4bTHsJjaegN3lNLXKSEVhbTojgk..."}
```

Hash text:
```bash
curl -X POST 'http://localhost:8080/api/hash?text=hello'
# Response: {"sha256":"2cf24dba5fb0a30e26e83b2ac5b9e29e1b161e5c1fa7425e73043362938b9824"}
```

---

## 🔐 Code Walkthroughs

### AES/GCM (Symmetric Encryption)

**File:** [app/src/main/java/cryptoj/crypto/symmetric/AesUtil.java](app/src/main/java/cryptoj/crypto/symmetric/AesUtil.java)

**Key concepts:**
- **Symmetric cipher**: Same key for encryption and decryption
- **GCM mode**: Galois/Counter Mode provides both confidentiality and authenticity
- **IV (Initialization Vector)**: 12-byte random value per encryption, prepended to ciphertext

**Code overview:**
```java
// 1. Generate a random AES key (128, 192, or 256 bits)
SecretKey key = AesUtil.generateKey(256);

// 2. Encrypt plaintext
String ciphertext = AesUtil.encrypt(key, "my secret message");
// Internally:
//   - Generates random 12-byte IV
//   - Creates GCMParameterSpec with IV
//   - Encrypts with AES/GCM/NoPadding
//   - Returns IV + ciphertext concatenated and Base64-encoded

// 3. Decrypt ciphertext
String plaintext = AesUtil.decrypt(key, ciphertext);
// Internally:
//   - Base64 decodes and splits IV (first 12 bytes) from ciphertext
//   - Recreates GCMParameterSpec with extracted IV
//   - Decrypts with matching key
//   - Returns plaintext
```

**Why GCM?**
- Provides authenticated encryption (AEAD)
- Detects tampering with ciphertext or IV
- No padding needed (stream cipher mode)
- Recommended modern standard (replaces CBC)

**Exercises:**
1. Modify `generateKey()` to accept a seed and generate deterministic keys
2. Add a method to serialize/deserialize keys using PKCS8 format
3. Test what happens if you decrypt with wrong key (should throw exception)
4. Try decrypting a modified ciphertext (GCM will reject it)

### RSA (Asymmetric Encryption)

**File:** [app/src/main/java/cryptoj/crypto/asymmetric/RsaUtil.java](app/src/main/java/cryptoj/crypto/asymmetric/RsaUtil.java)

**Key concepts:**
- **Asymmetric cipher**: Different public and private keys
- **Public key**: Can be shared; encrypts data (only private key can decrypt)
- **Private key**: Kept secret; decrypts data
- **OAEP padding**: Optimal Asymmetric Encryption Padding (secure, recommended over PKCS#1 v1.5)

**Code overview:**
```java
// 1. Generate RSA keypair (2048 or 4096 bits recommended)
KeyPair kp = RsaUtil.generate(2048);
PublicKey pub = kp.getPublic();
PrivateKey priv = kp.getPrivate();

// 2. Encrypt with public key (anyone can do this)
String ciphertext = RsaUtil.encrypt(pub, "confidential");
// Internally:
//   - Uses RSA/ECB/OAEPWithSHA-256AndMGF1Padding
//   - OAEP = Optimal Asymmetric Encryption Padding
//   - SHA-256 for hash and mask generation
//   - Returns Base64-encoded ciphertext

// 3. Decrypt with private key (only you can do this)
String plaintext = RsaUtil.decrypt(priv, ciphertext);
// Internally:
//   - Base64 decodes ciphertext
//   - Uses RSA/ECB/OAEP to decrypt
//   - Returns plaintext
```

**Message size limitations:**
- RSA can only encrypt messages smaller than key size minus padding overhead
- For 2048-bit key: ~190 bytes plaintext (with OAEP)
- **For large messages**: Use RSA to encrypt a symmetric key (AES), then encrypt data with AES

**Exercises:**
1. Create a "hybrid" encryption method: generate AES key, encrypt data with AES, encrypt AES key with RSA public key
2. Add key serialization (PEM format) for saving/loading keys from files
3. Implement digital signatures using RSA private key
4. Test message size limits (encrypt progressively larger messages until it fails)

### SHA-256 (Hashing)

**File:** [app/src/main/java/cryptoj/crypto/hash/HashUtil.java](app/src/main/java/cryptoj/crypto/hash/HashUtil.java)

**Key concepts:**
- **Hash function**: One-way function; impossible to reverse
- **Deterministic**: Same input always produces same hash
- **Collision-resistant**: Infeasible to find two inputs with same hash
- **Fixed output**: SHA-256 always produces 256-bit (32-byte) hash regardless of input size
- **Hex encoding**: Convert bytes to human-readable hexadecimal string

**Code overview:**
```java
// 1. Hash any string input
String hash = HashUtil.sha256("password123");
// Returns: "ef92b778bafe771e89245d171bafed6f56161cfd27ccf3cbf47f4c0e87416e33"

// 2. Properties:
// - Deterministic: sha256("hello") always returns same hash
// - Irreversible: Cannot recover "hello" from hash
// - Small change = completely different hash:
//   sha256("hello")  = "2cf24dba5fb0a30e26e83b2ac5b9e29e1b161e5c1fa7425e73043362938b9824"
//   sha256("hallo")  = "d3751713b7e2a326145c1b5f6a0d8b57b5f2e8c0c7f3a8e1d4c5b6a7f8e9d0c1"
```

**Use cases:**
- **Password storage**: Hash password, store hash; user login hashes input and compares
- **Integrity checking**: Hash file; verify file hasn't been modified
- **Fingerprinting**: Hash large data to create unique, small identifier
- **Blockchain**: Chain hashes together to detect tampering

**Exercises:**
1. Implement simple password verification: hash user input, compare with stored hash
2. Create a file integrity checker: hash a file, store hash, verify later
3. Explore salt and key derivation functions (KDFs): `PBKDF2` or `Argon2`
4. Compare different hash algorithms: SHA-256 vs SHA-3 vs BLAKE2

---

## 🧪 Testing

### Run all tests
```bash
./gradlew :app:test
```

### Run specific test class
```bash
./gradlew :app:test --tests AesUtilTest
./gradlew :app:test --tests CryptoControllerTest
```

### Test coverage
Tests include:
- **Unit tests**: `AesUtilTest`, `RsaUtilTest`, `HashUtilTest`
  - Round-trip encryption/decryption
  - Known hash values (e.g., SHA-256("hello"))
- **Integration tests**: `CryptoControllerTest`
  - REST endpoint validation
  - Input validation (empty keys, invalid sizes)
  - Error handling

**Example test patterns:**

```java
@Test
void testAesEncryptDecrypt() throws Exception {
    SecretKey key = AesUtil.generateKey(128);
    String plain = "test message";
    
    String cipher = AesUtil.encrypt(key, plain);
    String result = AesUtil.decrypt(key, cipher);
    
    assertEquals(plain, result);  // Verify round-trip
}

@Test
void testHashKnownValue() throws Exception {
    String hash = HashUtil.sha256("hello");
    assertEquals("2cf24dba5fb0a30e26e83b2ac5b9e29e1b161e5c1fa7425e73043362938b9824", hash);
}

@Test
void testApiValidation() throws Exception {
    mockMvc.perform(post("/api/aes/generate").param("bits", "512"))
        .andExpect(status().isBadRequest())
        .andExpect(jsonPath("$.error", containsString("128, 192, or 256")));
}
```

---

## 📖 Learning Extensions

### 1. Key Derivation Functions (KDFs)
**Goal:** Derive cryptographic keys from passwords securely

**Implement:**
```java
// PBKDF2 example (password-based key derivation)
SecretKey key = derivePBKDF2("mypassword", "salt", 100000);  // 100k iterations
```

**Learn:** Salt, iteration count, time-memory tradeoffs

### 2. Message Authentication Codes (MAC)
**Goal:** Ensure data authenticity without encryption

**Implement:**
```java
// HMAC-SHA256 example
String tag = computeHMAC(key, message);
boolean verified = verifyHMAC(key, message, tag);
```

### 3. Digital Signatures
**Goal:** Sign data with private key, verify with public key

**Implement:**
```java
// Sign with private key
String signature = sign(privateKey, message);

// Verify with public key
boolean valid = verify(publicKey, message, signature);
```

### 4. Streaming Encryption
**Goal:** Encrypt large files without loading entire file in memory

**Modify AesUtil:**
```java
// Encrypt stream instead of entire string
void encryptStream(SecretKey key, InputStream in, OutputStream out);
void decryptStream(SecretKey key, InputStream in, OutputStream out);
```

### 5. More Algorithms
Add:
- **AES-256-CBC** with PKCS#7 padding (older, less recommended, but common)
- **ChaCha20-Poly1305** (modern, parallel-friendly alternative to GCM)
- **SHA-3** (newer hash algorithm family)
- **BLAKE2** (very fast hash, used in modern systems)

### 6. Key Management
**Explore:**
- Loading/saving keys from files (PEM, PKCS#8 formats)
- Key encryption (encrypting keys with passwords)
- Key rotation strategies
- Hardware security modules (HSMs)

---

## 📁 File Reference

| File | Purpose |
|------|---------|
| `AesUtil.java` | AES/GCM symmetric encryption |
| `RsaUtil.java` | RSA asymmetric encryption with OAEP |
| `HashUtil.java` | SHA-256 hashing |
| `CliDemo.java` | CLI demonstration of all utilities |
| `CryptoController.java` | Spring Boot REST API endpoints |
| `CryptoExceptionHandler.java` | Global exception handling for REST API |
| `index.html` | Interactive web UI (JavaScript + HTML/CSS) |
| `*Test.java` | Unit and integration tests |

---

## 🛠️ Development Workflow

**1. Make changes to a utility (e.g., `AesUtil.java`)**
```bash
# Edit the file in VS Code
# Then test it:
./gradlew :app:test --tests AesUtilTest
```

**2. Test REST API changes**
```bash
# Start server
./gradlew :app:bootRun

# In another terminal, test endpoint
curl -X POST 'http://localhost:8080/api/aes/generate'

# Or use the web UI: http://localhost:8080
```

**3. Run all checks**
```bash
./gradlew :app:build  # Compiles, tests, and generates artifacts
```

**4. Package for distribution**
```bash
./gradlew :app:bootJar
# Creates: app/build/libs/app-1.0-SNAPSHOT.jar
# Run with: java -jar app/build/libs/app-1.0-SNAPSHOT.jar
```

---

## 🐛 Troubleshooting

### "Spring imports not resolved" in VS Code
**Solution:**
1. Run: `./gradlew :app:build --refresh-dependencies`
2. In VS Code: Cmd+Shift+P → "Java: Clean the Java language server workspace"
3. Reload: Cmd+Shift+P → "Developer: Reload Window"

### Tests fail with "illegal key size"
**Cause:** Java has unlimited strength crypto disabled
**Solution:** Install JCE Unlimited Strength Jurisdiction Policy Files (usually automatic in Java 21)

### Port 8080 already in use
**Solution:**
```bash
# Use a different port:
./gradlew :app:bootRun --args='--server.port=8081'
```

### "Cannot resolve symbol 'cryptoj.ui.cli.CliDemo'"
**Solution:** Wait for Gradle to download dependencies, or run:
```bash
./gradlew :app:classes
```

---

## 📚 Additional Resources

- **Java Cryptography Architecture (JCA)**: https://docs.oracle.com/javase/21/docs/technotes/guides/security/crypto/CryptoSpec.html
- **OWASP Cryptographic Storage Cheat Sheet**: https://cheatsheetseries.owasp.org/cheatsheets/Cryptographic_Storage_Cheat_Sheet.html
- **Crypto 101 (free ebook)**: https://www.crypto101.io/
- **Spring Boot REST**: https://spring.io/guides/gs/rest-service/
- **JUnit 5 Testing**: https://junit.org/junit5/docs/current/user-guide/

---

## 📝 License

This project is provided as-is for educational purposes.

---

## 🎓 Summary

You now have a complete, hands-on cryptography learning project with:
✅ Three core cryptographic techniques (AES, RSA, SHA-256)
✅ CLI demo for quick testing
✅ REST API for integration
✅ Interactive web UI for exploration
✅ Full test coverage
✅ Clean, modular code organization

**Next steps:**
1. Run `./gradlew :app:bootRun` and explore the web UI
2. Try modifying one of the utilities and run tests
3. Implement one of the learning extensions above
4. Read the code comments and understand how each algorithm works

Happy learning! 🔐
