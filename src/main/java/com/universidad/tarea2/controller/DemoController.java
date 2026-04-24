package com.universidad.tarea2.controller;

import com.universidad.tarea2.service.CompraService;
import com.universidad.tarea2.service.NotificacionService;
import java.util.Map;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api")
public class DemoController {

    private final NotificacionService notificacionService;
    private final CompraService compraService;

    public DemoController(NotificacionService notificacionService, CompraService compraService) {
        this.notificacionService = notificacionService;
        this.compraService = compraService;
    }

    @GetMapping("/notificaciones/email")
    public ResponseEntity<Map<String, String>> enviarEmail() {
        return ResponseEntity.ok(Map.of("resultado", notificacionService.enviarEmail()));
    }

    @GetMapping("/notificaciones/sms")
    public ResponseEntity<Map<String, String>> enviarSms() {
        return ResponseEntity.ok(Map.of("resultado", notificacionService.enviarSms()));
    }

    @GetMapping("/pagos/tarjeta")
    public ResponseEntity<Map<String, String>> pagarTarjeta() {
        return ResponseEntity.ok(Map.of("resultado", compraService.pagarConTarjeta()));
    }

    @GetMapping("/pagos/paypal")
    public ResponseEntity<Map<String, String>> pagarPaypal() {
        return ResponseEntity.ok(Map.of("resultado", compraService.pagarConPaypal()));
    }

    @GetMapping("/errores/ilegal")
    public ResponseEntity<Void> errorBadRequest() {
        throw new IllegalArgumentException("Parametro invalido enviado por el cliente");
    }

    @GetMapping("/errores/general")
    public ResponseEntity<Void> errorGeneral() {
        throw new RuntimeException("Fallo inesperado en el servidor");
    }
}
