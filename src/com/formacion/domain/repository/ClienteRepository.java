package com.formacion.domain.repository;

import com.formacion.domain.model.Cliente;
import com.formacion.domain.model.Email;

import java.util.List;
import java.util.Optional;

public interface ClienteRepository {

    void guardar(Cliente cliente);

    Optional<Cliente> buscarPorId(Long id);

    Optional<Cliente> buscarPorEmail(Email email);

    List<Cliente> buscarTodos();

    void eliminar(Long id);
}
