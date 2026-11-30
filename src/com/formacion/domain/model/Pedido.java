package com.formacion.domain.model;

import java.util.ArrayList;
import java.util.List;

public class Pedido {
    Long id;
    Long clienteId;
    EstadoPedido estado;
    List<LineaPedido> lineas = new ArrayList<>();

    public Pedido(
            Long id,
            Long clienteId) {


        if (id == null || id <= 0) {
            throw new IllegalArgumentException("ID no válido");
        }


        if (clienteId == null || clienteId <= 0) {
            throw new IllegalArgumentException(
                    "El cliente es obligatorio"
            );
        }

        this.id = id;
        this.clienteId = clienteId;
        this.estado = EstadoPedido.PENDIENTE;
    }

    //método de negocio
    public void anadirProducto(Long productoId, Precio precioActual, Cantidad cantidad) {

        if (estado != EstadoPedido.PENDIENTE) {
            throw new IllegalStateException(
                    "No se pueden añadir productos a un pedido " + estado
            );
        }

        if (precioActual == null || !precioActual.moneda().equals(Dinero.EUR)) {
            throw new IllegalArgumentException(
                    "El precio debe estar en euros"
            );
        }

        //si el producto ya está en el pedido, se incrementa la cantidad
        for (LineaPedido linea : lineas) {
            if (linea.getProductoId().equals(productoId)) {
                linea.incrementar(cantidad);
                return;
            }
        }

        //si no, nueva línea con el precio vigente en este momento
        lineas.add(new LineaPedido(productoId, precioActual, cantidad));
    }

    //método de negocio
    public void confirmar() {

        if (estado == EstadoPedido.CANCELADO) {
            throw new IllegalStateException(
                    "Un pedido cancelado no puede volver a confirmarse"
            );
        }

        if (estado != EstadoPedido.PENDIENTE) {
            throw new IllegalStateException(
                    "Solo se puede confirmar un pedido pendiente"
            );
        }

        if (lineas.isEmpty()) {
            throw new IllegalStateException(
                    "No se puede confirmar un pedido vacío"
            );
        }

        estado = EstadoPedido.CONFIRMADO;
    }

    //método de negocio
    public void enviar() {

        if (estado != EstadoPedido.CONFIRMADO) {
            throw new IllegalStateException(
                    "Solo se puede enviar un pedido confirmado"
            );
        }

        estado = EstadoPedido.ENVIADO;
    }

    //método de negocio
    public void cancelar() {

        if (estado == EstadoPedido.ENVIADO) {
            throw new IllegalStateException(
                    "No se puede cancelar un pedido ya enviado"
            );
        }

        if (estado == EstadoPedido.CANCELADO) {
            throw new IllegalStateException(
                    "El pedido ya está cancelado"
            );
        }

        estado = EstadoPedido.CANCELADO;
    }

    //importe total = suma de las líneas
    public Dinero importeTotal() {
        Dinero total = Dinero.cero(Dinero.EUR);
        for (LineaPedido linea : lineas) {
            total = total.sumar(linea.importe());
        }
        return total;
    }

    public Long getId() {
        return id;
    }

    public Long getClienteId() {
        return clienteId;
    }

    public EstadoPedido getEstado() {
        return estado;
    }

    //copia de solo lectura: las líneas solo se modifican a través del Pedido
    public List<LineaPedido> getLineas() {
        return List.copyOf(lineas);
    }
}
