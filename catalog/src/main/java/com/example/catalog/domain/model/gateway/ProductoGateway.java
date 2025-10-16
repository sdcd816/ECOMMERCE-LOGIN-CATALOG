package com.example.catalog.domain.model.gateway;

import com.example.catalog.domain.model.Producto;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import java.util.List;

public interface ProductoGateway {

    Producto guardarProducto(Producto producto);
    List<Producto> buscarProductos();
    Producto buscarProductoPorId (Long id);
    Producto actualizarProducto(Producto producto);
    void eliminarProducto (Long id);
    Producto buscarProductoPorNombre (String nombre);

    Page<Producto> obtenerTodos(Pageable pageable);




}
