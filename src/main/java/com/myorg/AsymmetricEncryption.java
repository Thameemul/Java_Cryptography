package com.myorg;

import javax.crypto.Cipher;
import java.nio.charset.StandardCharsets;
import java.security.*;
import java.util.HexFormat;

public class AsymmetricEncryption {

    public static KeyPair generateKey() throws NoSuchAlgorithmException {
        KeyPairGenerator keyPairGenerator = KeyPairGenerator.getInstance("RSA");
        keyPairGenerator.initialize(3072);
        return keyPairGenerator.generateKeyPair();
    }

    public static byte[] encrypt(String input, PublicKey publicKey)
            throws Exception {

        Cipher cipher = Cipher.getInstance("RSA");
        cipher.init(Cipher.ENCRYPT_MODE, publicKey);
        return cipher.doFinal(input.getBytes(StandardCharsets.UTF_8));
    }

    public static String decrypt(byte[] cipherText, PrivateKey privateKey) throws Exception {
        Cipher cipher = Cipher.getInstance("RSA");
        cipher.init(Cipher.DECRYPT_MODE, privateKey);
        byte[] plainText = cipher.doFinal(cipherText);
        return new String(plainText);
    }

    public static void process() throws Exception {
        System.out.println("--------------------Asymmetric Encryption------------------------");
        var keyPair = generateKey();
        var input = "Text for encrypting and decrypting test!";
        var publicKey = keyPair.getPublic();
        var privateKey = keyPair.getPrivate();
        byte[] cipherText = encrypt(input, publicKey);
        System.out.println("Public key: " + HexFormat.of().formatHex(publicKey.getEncoded()));
        System.out.println("Private key: " + HexFormat.of().formatHex(privateKey.getEncoded()));
        System.out.println("Cipher text: " + HexFormat.of().formatHex(cipherText));
        System.out.println("Plain text" + decrypt(cipherText, privateKey));
    }


}
