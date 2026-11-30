package com.formacion.domain.model;

public class LineaPedido {
    Long productoId;
    Precio precioAplicado;
    Cantidad cantidad;

    LineaPedido(Long productoId, Precio precioAplicado, Cantidad cantidad) {

        if (productoId == null || productoId <= 0) {
            throw new IllegalArgumentException("Producto no válido");
        }

        if (precioAplicado == null) {
            throw new IllegalArgumentException("El precio es obligatorio");
        }

        if (cantidad == null) {
            throw new IllegalArgumentException("La cantidad es obligatoria");
        }

        this.productoId = productoId;
        this.precioAplicado = precioAplicado;
        this.cantidad = cantidad;
    }

    public Dinero importe() {
        return precioAplicado.por(cantidad);
    }

    void incrementar(Cantidad adicional) {
        cantidad = cantidad.sumar(adicional);
    }

    public Long getProductoId() {
        return productoId;
    }

    public Precio getPrecioAplicado() {
        return precioAplicado;
    }

    public Cantidad getCantidad() {
        return cantidad;
    }
}
