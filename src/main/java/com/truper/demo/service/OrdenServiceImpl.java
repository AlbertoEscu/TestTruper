package com.truper.demo.service;


import org.springframework.stereotype.Service;

import com.truper.demo.entity.Orden;
import com.truper.demo.repository.OrdenRepository;

@Service
public class OrdenServiceImpl implements OrdenService{

    OrdenRepository repository;

    public Orden crearOrden(Orden orden) {

        Double total;

        total = orden.getProductos().stream()
                .mapToDouble(producto -> producto.getPrecio().doubleValue())
                .sum();
        orden.setTotal(total);

        repository.save(orden);

        return orden;
    }

    public Orden  obtenerOrden(int id) {
        Orden orden = repository.findById(id).orElseThrow(() -> new RuntimeException("Orden no encontrada"));

        return orden;
    }

}
