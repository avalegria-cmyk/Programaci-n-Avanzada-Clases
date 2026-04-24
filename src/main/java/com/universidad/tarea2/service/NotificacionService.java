package com.universidad.tarea2.service;

import com.universidad.tarea2.notification.Notificador;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.stereotype.Service;

@Service
public class NotificacionService {

    private final Notificador emailNotificador;
    private final Notificador smsNotificador;

    public NotificacionService(
            @Qualifier("emailNotificador") Notificador emailNotificador,
            @Qualifier("smsNotificador") Notificador smsNotificador
    ) {
        this.emailNotificador = emailNotificador;
        this.smsNotificador = smsNotificador;
    }

    public String enviarEmail() {
        return emailNotificador.enviar();
    }

    public String enviarSms() {
        return smsNotificador.enviar();
    }
}
