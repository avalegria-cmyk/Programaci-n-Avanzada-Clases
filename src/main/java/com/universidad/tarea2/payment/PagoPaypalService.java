package com.universidad.tarea2.payment;

import org.springframework.stereotype.Service;

@Service("pagoPaypal")
public class PagoPaypalService implements Pago {

    @Override
    public String procesar() {
        return "Pago con PayPal";
    }
}
