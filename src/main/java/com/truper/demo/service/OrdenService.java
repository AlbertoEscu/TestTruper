package com.truper.demo.service;

import com.truper.demo.entity.Orden;

public interface OrdenService {

    Orden crearOrden(Orden orden);

    Orden obtenerOrden(int id);

}
