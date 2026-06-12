package com.edi.integration_elk.web.rest;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api")
public class HumanResources {

    private final Logger log = LoggerFactory.getLogger(HumanResources.class);

    @GetMapping("/data")
    public ResponseEntity<String> getData() {
        String result = "Testing untuk integrasi dengan ELK";
        log.info("result : {}", result);
        return ResponseEntity.ok(result);
    }

    @GetMapping("/data/{id}")
    public ResponseEntity<String> getData(@PathVariable("id") int id) {
        String result = "Testing untuk integrasi dengan ELK";
        if (id == 1){
            result = "id ditemukan";
        } else {
            result = "id yang diinput tidak ditemukan!";
        }

        log.info("result : {}", result);
        return ResponseEntity.ok(result);
    }

}
