package org.vhalonzo.webapp.store.services;

import org.vhalonzo.webapp.store.models.Categoria;
import org.vhalonzo.webapp.store.models.Producto;

import java.util.Arrays;
import java.util.List;
import java.util.Optional;

public class ProductoServiceImpl implements ProductoService {
    @Override
    public List<Producto> listar() {
        return Arrays.asList(new Producto(1L, "notebook", "computacion", 700),
                new Producto(2l, "mesa escritorio", "ofcina", 100),
                new Producto(3L, "teclado", "computacion", 10));
    }

    @Override
    public Optional<Producto> buscarProducto(String nombre) {

        return listar().stream().filter(p -> {
                    if (nombre == null || nombre.isBlank()) {
                        return false;
                    }
                    return p.getNombre().contains(nombre);
                }
        ).findFirst();

    }

    @Override
    public Optional<Producto> porId(Long id) {
        return listar().stream().filter(p -> p.getId().equals(id)).findAny();
    }

    @Override
    public void guardar(Producto producto) {

    }

    @Override
    public void eliminar(Long id) {

    }

    @Override
    public List<Categoria> listarCategoria() {
        return null;
    }

    @Override
    public Optional<Categoria> porIdCategoria(Long id) {
        return Optional.empty();
    }
}
