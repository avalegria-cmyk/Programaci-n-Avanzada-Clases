package com.universidad.tarea2.service;

import com.universidad.tarea2.payment.Pago;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.stereotype.Service;

@Service
public class CompraService {

    private final Pago pagoTarjeta;
    private final Pago pagoPaypal;

    public CompraService(
            @Qualifier("pagoTarjeta") Pago pagoTarjeta,
            @Qualifier("pagoPaypal") Pago pagoPaypal
    ) {
        this.pagoTarjeta = pagoTarjeta;
        this.pagoPaypal = pagoPaypal;
    }

    public String pagarConTarjeta() {
        return pagoTarjeta.procesar();
    }

    public String pagarConPaypal() {
        return pagoPaypal.procesar();
    }
}
