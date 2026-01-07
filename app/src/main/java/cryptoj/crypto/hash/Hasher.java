package cryptoj.crypto.hash;

/**
 * Small interface for hash utilities.
 */
public interface Hasher {
    String sha256(String input) throws Exception;
}
