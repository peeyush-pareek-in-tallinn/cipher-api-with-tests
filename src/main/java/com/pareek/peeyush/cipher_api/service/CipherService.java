package com.pareek.peeyush.cipher_api.service;

// Interface for all ciphers classes

public interface CipherService {

    String encrypt(String text);
    String decrypt(String text);

}
