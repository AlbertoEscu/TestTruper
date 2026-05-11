package com.truper.demo.service;

import org.springframework.stereotype.Service;

import com.truper.demo.entity.Producto;
import com.truper.demo.repository.ProductoRepository;

@Service
public class ProductoServiceImpl implements ProductoService {


    ProductoRepository repository;

    public Producto crearProducto() {

        //18156 – Esmeriladora angular - $625 y 17193 – Pala redonda- $100.50

        Producto producto1 = new Producto();
        producto1.setCodigo("18156");
        producto1.setDescripcion("Esmeriladora angular");
        producto1.setPrecio(625.00);

        Producto producto2 = new Producto();
        producto1.setCodigo("17193");
        producto1.setDescripcion("Pala redonda");
        producto1.setPrecio(100.50);

        repository.save(producto1);
        repository.save(producto2);

        return producto1;
    }

    public Producto actualizarProducto(int productoId, double precio) {

        Producto producto = repository.findById(productoId).orElseThrow(() -> new RuntimeException("Producto no encontrado"));

        producto.setPrecio(precio);

        repository.save(producto);

        return producto;
    }



}
