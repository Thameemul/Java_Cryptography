package com.myorg;

import javax.crypto.Cipher;
import javax.crypto.KeyGenerator;
import javax.crypto.SecretKey;
import javax.crypto.spec.IvParameterSpec;
import java.nio.charset.StandardCharsets;
import java.security.NoSuchAlgorithmException;
import java.security.SecureRandom;
import java.util.HexFormat;

public class SymmetricEncryption {

    public static SecretKey generateKey() throws NoSuchAlgorithmException {
        KeyGenerator keygenerator = KeyGenerator.getInstance("AES");
        keygenerator.init(128);
        return keygenerator.generateKey();
    }

    public static IvParameterSpec generateIv() {
        byte[] initializationVector = new byte[16];
        SecureRandom secureRandom = new SecureRandom();
        secureRandom.nextBytes(initializationVector);
        return new IvParameterSpec(initializationVector);
    }

    public static byte[] encrypt(String input, SecretKey key, IvParameterSpec iv)
            throws Exception {
        // transformation "AES/CFB8/NoPadding" is combination of Cipher Algorithm/Cipher Algorithm mode/Cipher Algorithm padding
        // https://docs.oracle.com/en/java/javase/25/docs/specs/security/standard-names.html#cipher-algorithms
        Cipher cipher = Cipher.getInstance("AES/CFB8/NoPadding");
        cipher.init(Cipher.ENCRYPT_MODE, key, iv);
        return cipher.doFinal(input.getBytes(StandardCharsets.UTF_8));
    }

    public static String decrypt(byte[] cipherText, SecretKey key, IvParameterSpec iv) throws Exception {
        Cipher cipher = Cipher.getInstance("AES/CFB8/NoPadding");
        cipher.init(Cipher.DECRYPT_MODE, key, iv);
        byte[] plainText = cipher.doFinal(cipherText);
        return new String(plainText);
    }

    public static void process() throws Exception {
        System.out.println("--------------------Symmetric Encryption------------------------");
        var secretKey = generateKey();
        var ivParameterSpec = generateIv();
        var input = "Text for encrypting and decrypting test!";
        byte[] cipherText = encrypt(input, secretKey, ivParameterSpec);
        System.out.println("Secret key: " + HexFormat.of().formatHex(secretKey.getEncoded()));
        System.out.println("Cipher text: " + HexFormat.of().formatHex(cipherText));
        System.out.println("Plain text" + decrypt(cipherText, secretKey, ivParameterSpec));
    }



}
