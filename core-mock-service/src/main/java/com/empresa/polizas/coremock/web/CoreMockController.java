package com.empresa.polizas.coremock.web;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import java.util.Map;

@RestController
public class CoreMockController {
    private static final Logger log = LoggerFactory.getLogger(CoreMockController.class);

    @PostMapping("/core-mock/evento")
    public Map<String, Object> receiveEvent(@RequestBody Map<String, Object> payload) {
        // Requisito: registrar en logs que se intento enviar evento al CORE.
        log.info("CORE MOCK recibió evento={}", payload);
        return Map.of("status", "OK", "detalle", "Evento recibido por core-mock");
    }
}
