package com.example.catalog.infrastructure.driver_adapters.jpa_repository;

import com.example.catalog.domain.model.Producto;
import com.example.catalog.domain.model.gateway.ProductoGateway;
import com.example.catalog.infrastructure.mapper.ProductoMapper;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.stream.Collectors;

@Repository
@RequiredArgsConstructor
public class ProductoGatewayImpl implements ProductoGateway {

    private final ProductoMapper productoMapper;
    private final ProductoDataJpaRepository repository;

    @Override
    public Producto guardarProducto(Producto producto) {
        ProductoData productoData = productoMapper.toProductoData(producto);
        return productoMapper.toProducto(repository.save(productoData));
    }

    @Override
    public List<Producto> buscarProductos() {
        List<ProductoData> productosData = repository.findAll();
        return productosData.stream()
                .map(productoMapper::toProducto)
                .collect(Collectors.toList());
    }

    @Override
    public Producto buscarProductoPorId(Long id) {
        return repository.findById(id)
                .map(productoData -> productoMapper.toProducto(productoData))
                .orElseThrow(() -> new RuntimeException("Producto no encontrado"));
    }

    @Override
    public Producto actualizarProducto(Producto producto) {

        ProductoData  productoDataActualizar = productoMapper.toProductoData(producto);

        if(!repository.existsById(productoDataActualizar.getId())){

            throw new RuntimeException("Usuario con id" + productoDataActualizar.getId() + "no existe");

        }
        return productoMapper.toProducto(repository.save(productoDataActualizar));
    }

    @Override
    public void eliminarProducto(Long id) {
        repository.deleteById(id);
    }

    @Override
    public Producto buscarProductoPorNombre(String nombre) {
        return repository.findByNombre(nombre)
                .map(productoMapper::toProducto)
                .orElse(null);
    }

    @Override
    public Page<Producto> obtenerTodos(Pageable pageable) {
        return repository.findAll(pageable)
                .map(productoMapper::toProducto);
    }

}
