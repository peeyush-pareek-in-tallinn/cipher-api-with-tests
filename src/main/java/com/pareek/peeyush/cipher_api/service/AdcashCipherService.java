package com.pareek.peeyush.cipher_api.service;

// Adcash cipher implementation

import org.springframework.stereotype.Service;

import java.util.HashMap;
import java.util.Map;

@Service
public class AdcashCipherService implements CipherService {
    @Override
    public String encrypt(String text) {
        return convert(text);
    }

    @Override
    public String decrypt(String text) {
        return convert(text);
    }

    private String convert(String input) {
        Map<Character, Character> LOOKUP_TABLE = new HashMap<>();
            LOOKUP_TABLE.put('A', 'Z');
            LOOKUP_TABLE.put('B', 'Y');
            LOOKUP_TABLE.put('C', 'X');
            LOOKUP_TABLE.put('D', 'W');
            LOOKUP_TABLE.put('E', 'V');
            LOOKUP_TABLE.put('F', 'U');
            LOOKUP_TABLE.put('G', 'T');
            LOOKUP_TABLE.put('H', 'S');
            LOOKUP_TABLE.put('I', 'R');
            LOOKUP_TABLE.put('J', 'Q');
            LOOKUP_TABLE.put('K', 'P');
            LOOKUP_TABLE.put('L', 'O');
            LOOKUP_TABLE.put('M', 'N');
            LOOKUP_TABLE.put('N', 'M');
            LOOKUP_TABLE.put('O', 'L');
            LOOKUP_TABLE.put('P', 'K');
            LOOKUP_TABLE.put('Q', 'J');
            LOOKUP_TABLE.put('R', 'I');
            LOOKUP_TABLE.put('S', 'H');
            LOOKUP_TABLE.put('T', 'G');
            LOOKUP_TABLE.put('U', 'F');
            LOOKUP_TABLE.put('V', 'E');
            LOOKUP_TABLE.put('W', 'D');
            LOOKUP_TABLE.put('X', 'C');
            LOOKUP_TABLE.put('Y', 'B');
            LOOKUP_TABLE.put('Z', 'A');

            StringBuilder convertedString = new StringBuilder();

            for (char eachChar : input.toCharArray()) {
                if (eachChar >= 'a' && eachChar <= 'z') {
                    char mappedChar = LOOKUP_TABLE.get(Character.toUpperCase(eachChar));
                    convertedString.append(Character.toLowerCase(mappedChar));
                } else if (eachChar >= 'A' && eachChar <= 'Z') {
                    convertedString.append(LOOKUP_TABLE.get(eachChar));
                } else {
                    convertedString.append(eachChar);
                }
            }
            return convertedString.toString();
    }
}
