package com.pareek.peeyush.cipher_api.controller;

import com.pareek.peeyush.cipher_api.model.CipherRequest;
import com.pareek.peeyush.cipher_api.service.AdcashCipherService;
import com.pareek.peeyush.cipher_api.service.CipherService;
import com.pareek.peeyush.cipher_api.service.ROT13CipherService;
import org.springframework.web.bind.annotation.*;

import java.util.Map;

// REST endpoints
@RestController
@RequestMapping("/api/cipher")
@CrossOrigin(origins = "*")
public class CipherController {

    CipherService cipherService;
    private final Map<String, CipherService> cipherServiceMap;

    public CipherController(AdcashCipherService adcash, ROT13CipherService rot13) {
        cipherServiceMap = Map.of("adcash", adcash, "rot13", rot13);
    }

    @PostMapping("/encrypt")
    public String encrypt(@RequestBody CipherRequest cipherRequest) {
        cipherService = cipherServiceMap.get(cipherRequest.getAlgorithm().toLowerCase());
        if (cipherService == null) throw new IllegalArgumentException("Requested algorithm not supported!");
        return cipherService.encrypt(cipherRequest.getText());
    }

    @PostMapping("/decrypt")
    public String decrypt(@RequestBody CipherRequest cipherRequest) {
        cipherService = cipherServiceMap.get(cipherRequest.getAlgorithm().toLowerCase());
        if (cipherService == null) throw new IllegalArgumentException("Requested algorithm not supported!");
        return cipherService.decrypt(cipherRequest.getText());
    }
}
