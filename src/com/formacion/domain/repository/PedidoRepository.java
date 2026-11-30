package com.formacion.domain.repository;

import com.formacion.domain.model.Pedido;

import java.util.List;
import java.util.Optional;

public interface PedidoRepository {

    void guardar(Pedido pedido);

    Optional<Pedido> buscarPorId(Long id);

    List<Pedido> buscarPorCliente(Long clienteId);

    List<Pedido> buscarTodos();

    void eliminar(Long id);
}
