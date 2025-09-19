package com.myorg;

import com.myorg.cryptography.AsymmetricEncryption;
import com.myorg.cryptography.DigitalSignature;
import com.myorg.cryptography.SymmetricEncryption;

import java.security.Provider;
import java.security.Security;
import java.util.Set;
import java.util.TreeSet;

public class Main {
    public static void main(String[] args) {
        System.out.println("Hello world!");


        Set<String> algos = new TreeSet<>();
        for (Provider provider : Security.getProviders()) {
            Set<Provider.Service> service = provider.getServices();
            service.stream().map(Provider.Service::getAlgorithm).forEach(algos::add);
        }
        algos.forEach(System.out::println);

        try {
            SymmetricEncryption.process("Testing symmetric encryption!");
            AsymmetricEncryption.process("Testing asymmetric encryption!");
            DigitalSignature.rawImpl.process("Testing Message digest finger print verification!");
            DigitalSignature.signImpl.process("Testing Message digest finger print verification!");
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }
}