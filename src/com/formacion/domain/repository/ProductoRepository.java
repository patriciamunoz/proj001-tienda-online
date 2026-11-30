package com.formacion.domain.repository;

import com.formacion.domain.model.Producto;

import java.util.List;
import java.util.Optional;

public interface ProductoRepository {

    void guardar(Producto producto);

    Optional<Producto> buscarPorId(Long id);

    List<Producto> buscarTodos();

    void eliminar(Long id);
}
