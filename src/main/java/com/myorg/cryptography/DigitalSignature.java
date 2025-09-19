package com.myorg.cryptography;

import javax.crypto.Cipher;
import java.nio.charset.StandardCharsets;
import java.security.*;
import java.util.Arrays;
import java.util.HexFormat;

/*
https://chatgpt.com/share/68cc7b48-f93c-8007-8869-04b91e7618d9
The Digital signature is nothing but hashing the message using message digest
and the digest is encrypted using the sender private key
 */
public class DigitalSignature {

    public static final String Ed25519 = "Ed25519";

    public static class rawImpl {


        public static byte[] getDigitalSignature(byte[] input, PrivateKey privateKey) throws Exception {
            MessageDigest messageDigest = MessageDigest.getInstance("SHA-256");
            byte[] messageHash = messageDigest.digest(input);

            Cipher cipher = Cipher.getInstance("RSA");
            cipher.init(Cipher.ENCRYPT_MODE, privateKey);
            return cipher.doFinal(messageHash);
        }

        public static boolean verify(byte[] plainText, byte[] digitalSignature, PublicKey publicKey) throws Exception {
            MessageDigest messageDigest = MessageDigest.getInstance("SHA-256");
            byte[] hashedMessage = messageDigest.digest(plainText);

            // Decrypt messageHash from digital signature
            Cipher cipher = Cipher.getInstance("RSA");
            cipher.init(Cipher.DECRYPT_MODE, publicKey);
            byte[] decryptedMessageHash = cipher.doFinal(digitalSignature);

            // Compare with calculated message hash
            return Arrays.equals(hashedMessage, decryptedMessageHash);

        }

        public static void process(String text) throws Exception {
            System.out.println("--------------------Digital Signature (Raw implementation)------------------------");
            KeyPairGenerator keyPairGenerator = KeyPairGenerator.getInstance("RSA");
            KeyPair keyPair = keyPairGenerator.generateKeyPair();

            byte[] input = text.getBytes(StandardCharsets.UTF_8);
            byte[] digitalSignature = getDigitalSignature(input, keyPair.getPrivate());

            System.out.println("Signature Value: " + HexFormat.of().formatHex(digitalSignature));
            System.out.println("Verification: " + verify(input, digitalSignature, keyPair.getPublic()));

        }
    }

    public static class signImpl {

        public static byte[] generateDigitalSignature(String input, PrivateKey privateKey) throws Exception {
            Signature signature = Signature.getInstance(Ed25519);
            signature.initSign(privateKey);
            signature.update(input.getBytes());

            return signature.sign();
        }

        public static boolean verifyDigitalSignature(String input, byte[] digitalSignature, PublicKey publicKey)
                throws Exception {
            Signature signature = Signature.getInstance(Ed25519);
            signature.initVerify(publicKey);
            signature.update(input.getBytes());
            return signature.verify(digitalSignature);
        }


        public static void process(String input) throws Exception {
            System.out.println("--------------------Digital Signature (Raw implementation)------------------------");

            KeyPair keyPair = KeyPairGenerator.getInstance(Ed25519).generateKeyPair();
            byte[] digitalSignature = generateDigitalSignature(input, keyPair.getPrivate());

            System.out.println("Signature Value: " + HexFormat.of().formatHex(digitalSignature));
            System.out.println("Verification: " + verifyDigitalSignature(input, digitalSignature, keyPair.getPublic()));

        }
    }
}
