package com.truper.demo.service;

import com.truper.demo.entity.Producto;

public interface ProductoService {

    Producto crearProducto();

    Producto actualizarProducto(int productoId, double precio);

}
