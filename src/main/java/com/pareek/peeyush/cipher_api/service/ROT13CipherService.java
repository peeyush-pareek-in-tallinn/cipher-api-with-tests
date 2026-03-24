package com.pareek.peeyush.cipher_api.service;

// ROT13 cipher implementation

import org.springframework.stereotype.Service;

@Service
public class ROT13CipherService implements CipherService {
    @Override
    public String encrypt(String text) {
        return convert(text);
    }

    @Override
    public String decrypt(String text) {
        return convert(text);
    }

    private String convert(String input) {
        StringBuilder convertedString = new StringBuilder();

        for(char eachChar : input.toCharArray()) {
            if (eachChar >= 'a' && eachChar <= 'z') {
                convertedString.append((char)(((eachChar - 'a' + 13) % 26) + 'a'));
            } else if(eachChar >= 'A' && eachChar <= 'Z') {
                convertedString.append((char)(((eachChar - 'A' + 13) % 26) + 'A'));
            } else {
                convertedString.append(eachChar);
            }
        }
        return convertedString.toString();
    }
}
