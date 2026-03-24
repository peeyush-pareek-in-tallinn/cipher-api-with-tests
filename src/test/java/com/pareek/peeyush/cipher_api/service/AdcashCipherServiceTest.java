package com.pareek.peeyush.cipher_api.service;

// Test cases for Adcash cipher service implementation

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class AdcashCipherServiceTest {

    private final AdcashCipherService adcashCipherService = new AdcashCipherService();

    @Test
    void encrypt_Decrypt_ShouldReturnOriginalText() {
        String text = "Hello World!";

        String encrypted = adcashCipherService.encrypt(text);
        String decrypted = adcashCipherService.decrypt(encrypted);

        assertEquals(text, decrypted,
                "This should return the original message: \"Hello World!\"");
    }

    @Test
    void encrypt_WhenInputHasEmptyString_ShouldReturnEmptyString() {
        String text = "";
        String expected = "";

        String actual = adcashCipherService.encrypt(text);

        assertEquals(expected, actual,
                "AdCash encrypt should return empty strings");
    }

    @Test
    void encrypt_WhenInputHasNonAlphabeticChars_ShouldNotTransformThem() {
        String text = "Hello123 World&%";
        String expected = "Svool123 Dliow&%";

        String actual = adcashCipherService.encrypt(text);

        assertEquals(expected, actual,
                "AdCash encrypt should not transform non-alphabetic characters");
    }

    @Test
    void encrypt_WhenInputHasDifferentCases_ShouldPreserveThem() {
        String text = "HELLO world";
        String expected = "SVOOL dliow";

        String actual = adcashCipherService.encrypt(text);

        assertEquals(expected, actual,
                "AdCash encryption should correctly handle upper and lower cases");
    }

    @Test
    void decrypt_WhenInputHasEmptyString_ShouldReturnEmptyString() {
        String text = "";
        String expected = "";

        String actual = adcashCipherService.decrypt(text);

        assertEquals(expected, actual,
                "AdCash decrypt should return empty strings");
    }

    @Test
    void decrypt_WhenInputHasNonAlphabeticChars_ShouldNotTransformThem() {
        String text = "Svool123 Dliow&%";
        String expected = "Hello123 World&%";

        String actual = adcashCipherService.decrypt(text);

        assertEquals(expected, actual,
                "AdCash decrypt should not transform non-alphabetic characters");
    }

    @Test
    void decrypt_WhenInputHasDifferentCases_ShouldPreserveThem() {
        String text = "SVOOL dliow";
        String expected = "HELLO world";

        String actual = adcashCipherService.decrypt(text);
        assertEquals(expected, actual,
                "AdCash decryption should correctly handle upper and lower cases");
    }
}