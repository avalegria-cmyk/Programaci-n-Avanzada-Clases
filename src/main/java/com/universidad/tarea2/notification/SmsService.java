package com.universidad.tarea2.notification;

import org.springframework.stereotype.Service;

@Service("smsNotificador")
public class SmsService implements Notificador {

    @Override
    public String enviar() {
        return "Enviando SMS";
    }
}
