package com.formacion.domain.model;

public record Cantidad(int valor) {

    public Cantidad {

        if (valor <= 0) {
            throw new IllegalArgumentException(
                    "La cantidad debe ser mayor que cero"
            );
        }
    }

    public Cantidad sumar(Cantidad otra) {
        return new Cantidad(valor + otra.valor);
    }
}
