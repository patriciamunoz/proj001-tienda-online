package com.formacion.domain.model;

public record Direccion(String calle, String ciudad, String codigoPostal) {
    public Direccion {

        if (calle == null || calle.isBlank()) {
            throw new IllegalArgumentException("La calle es obligatoria");
        }

        if (ciudad == null || ciudad.isBlank()) {
            throw new IllegalArgumentException("La ciudad es obligatoria");
        }

        if (codigoPostal == null || !codigoPostal.matches("\\d{5}")) {
            throw new IllegalArgumentException("Código postal no válido");
        }
    }
}
