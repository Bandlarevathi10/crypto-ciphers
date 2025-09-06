package crypto;

import java.math.BigInteger;
import java.util.*;

public class EncryptDecrypt {

    // ========== Caesar Cipher ==========
    public static String caesarEncrypt(String text, int shift) {
        StringBuilder result = new StringBuilder();
        for (char c : text.toCharArray()) {
            if (Character.isLetter(c)) {
                char base = Character.isUpperCase(c) ? 'A' : 'a';
                result.append((char) ((c - base + shift) % 26 + base));
            } else {
                result.append(c);
            }
        }
        return result.toString();
    }

    public static String caesarDecrypt(String text, int shift) {
        return caesarEncrypt(text, 26 - (shift % 26));
    }

    // ========== Playfair Cipher (Simplified) ==========
    public static String playfairEncrypt(String text, String key) {
        return "[Playfair encryption not fully implemented] " + text;
    }

    public static String playfairDecrypt(String text, String key) {
        return "[Playfair decryption not fully implemented] " + text;
    }

    // ========== RSA Demo ==========
    private static BigInteger n, e, d;

    public static void generateRSAKeys() {
        BigInteger p = BigInteger.valueOf(61);
        BigInteger q = BigInteger.valueOf(53);
        n = p.multiply(q);
        BigInteger phi = (p.subtract(BigInteger.ONE)).multiply(q.subtract(BigInteger.ONE));
        e = BigInteger.valueOf(17);
        d = e.modInverse(phi);
    }

    public static String getRSAKeys() {
        return "Public Key: (" + e + ", " + n + ")\nPrivate Key: (" + d + ", " + n + ")";
    }

    public static BigInteger rsaEncrypt(int msg) {
        return BigInteger.valueOf(msg).modPow(e, n);
    }

    public static BigInteger rsaDecrypt(BigInteger cipher) {
        return cipher.modPow(d, n);
    }
}
