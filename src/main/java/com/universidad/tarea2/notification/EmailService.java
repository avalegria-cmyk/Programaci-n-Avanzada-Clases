package com.universidad.tarea2.notification;

import org.springframework.stereotype.Service;

@Service("emailNotificador")
public class EmailService implements Notificador {

    @Override
    public String enviar() {
        return "Enviando email";
    }
}
