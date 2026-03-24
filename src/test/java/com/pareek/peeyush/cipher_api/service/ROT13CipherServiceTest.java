package com.pareek.peeyush.cipher_api.service;

// Test cases for ROT13 cipher service implementation

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class ROT13CipherServiceTest {

    private final ROT13CipherService rot13CipherService = new ROT13CipherService();

    @Test
    void encrypt_Decrypt_ShouldReturnOriginalText() {
        String text = "Hello World!";

        String encrypted = rot13CipherService.encrypt(text);
        String decrypted = rot13CipherService.decrypt(encrypted);

        assertEquals(text, decrypted, "This should return the original message: Hello World!");
    }

    @Test
    void encrypt_WhenInputHasEmptyString_ShouldReturnEmptyString() {
        String text = "";
        String expected = "";

        String actual = rot13CipherService.encrypt(text);

        assertEquals(expected, actual,
                "Rot13 encrypt should return empty strings");
    }

    @Test
    void encrypt_WhenInputHasNonAlphabeticChars_ShouldNotTransformThem() {
        String text = "Hello123 World&%";
        String expected = "Uryyb123 Jbeyq&%";

        String actual = rot13CipherService.encrypt(text);

        assertEquals(expected, actual,
                "Rot13 encrypt should not transform non-alphabetic characters");
    }

    @Test
    void encrypt_WhenInputHasDifferentCases_ShouldPreserveThem() {
        String text = "HELLO world";
        String expected = "URYYB jbeyq";

        String actual = rot13CipherService.encrypt(text);

        assertEquals(expected, actual,
                "Rot13 encryption should correctly handle upper and lower cases");
    }

    @Test
    void decrypt_WhenInputHasEmptyString_ShouldReturnEmptyString() {
        String text = "";
        String expected = "";

        String actual = rot13CipherService.decrypt(text);

        assertEquals(expected, actual,
                "Rot13 decrypt should return empty strings");
    }

    @Test
    void decrypt_WhenInputHasNonAlphabeticChars_ShouldNotTransformThem() {
        String text = "Uryyb123 Jbeyq&%";
        String expected = "Hello123 World&%";

        String actual = rot13CipherService.decrypt(text);

        assertEquals(expected, actual,
                "Rot13 decrypt should not transform non-alphabetic characters");
    }

    @Test
    void decrypt_WhenInputHasDifferentCases_ShouldPreserveThem() {
        String text = "URYYB jbeyq";
        String expected = "HELLO world";

        String actual = rot13CipherService.decrypt(text);
        assertEquals(expected, actual,
                "Rot13 decryption should correctly handle upper and lower cases");
    }
}
