package com.pareek.peeyush.cipher_api.model;

// Request object: text + algorithm + key (if applicable)

public class CipherRequest {

    private String text;
    private String algorithm;

    public String getText() {
        return text;
    }

    public void setText(String text) {
        this.text = text;
    }

    public String getAlgorithm() {
        return algorithm;
    }

    public void setAlgorithm(String algorithm) {
        this.algorithm = algorithm;
    }
}
