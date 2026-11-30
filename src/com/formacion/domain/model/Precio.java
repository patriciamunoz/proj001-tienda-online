package com.formacion.domain.model;

public record Precio(Dinero valor) {
    public Precio {
        if (valor == null) {
            throw new IllegalArgumentException("El precio es obligatorio");
        }

        if (!valor.esPositivo()) {
            throw new IllegalArgumentException(
                    "El precio debe ser positivo"
            );
        }
    }

    public static Precio euros(String importe) {
        return new Precio(Dinero.euros(importe));
    }

    public Dinero por(Cantidad cantidad) {
        return valor.multiplicar(cantidad.valor());
    }

    public String moneda() {
        return valor.moneda();
    }
}
