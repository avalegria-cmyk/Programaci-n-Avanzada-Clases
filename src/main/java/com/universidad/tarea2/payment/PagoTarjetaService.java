package com.universidad.tarea2.payment;

import org.springframework.stereotype.Service;

@Service("pagoTarjeta")
public class PagoTarjetaService implements Pago {

    @Override
    public String procesar() {
        return "Pago con tarjeta";
    }
}
