package com.formacion.domain.model;

import java.math.BigDecimal;
import java.math.RoundingMode;

public record Dinero(BigDecimal importe, String moneda) {

    public static final String EUR = "EUR";

    public Dinero {

        if (importe == null) {
            throw new IllegalArgumentException("El importe es obligatorio");
        }

        if (importe.signum() < 0) {
            throw new IllegalArgumentException(
                    "El importe no puede ser negativo"
            );
        }

        if (moneda == null || !moneda.matches("[A-Z]{3}")) {
            throw new IllegalArgumentException("Moneda no válida");
        }

        importe = importe.setScale(2, RoundingMode.HALF_EVEN);
    }

    public static Dinero euros(String importe) {
        return new Dinero(new BigDecimal(importe), EUR);
    }

    public static Dinero cero(String moneda) {
        return new Dinero(BigDecimal.ZERO, moneda);
    }

    public Dinero sumar(Dinero otro) {

        if (!moneda.equals(otro.moneda)) {
            throw new IllegalArgumentException(
                    "No se pueden sumar monedas distintas"
            );
        }

        return new Dinero(importe.add(otro.importe), moneda);
    }

    public Dinero multiplicar(int factor) {
        return new Dinero(importe.multiply(BigDecimal.valueOf(factor)), moneda);
    }

    public boolean esPositivo() {
        return importe.signum() > 0;
    }
}