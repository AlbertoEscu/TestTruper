package com.truper.demo.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.truper.demo.entity.Orden;
import com.truper.demo.service.OrdenService;

@RestController
@RequestMapping("/api/ordenes")
public class OrdenController {

    OrdenService service;


    @PostMapping
    public Orden crearOrden(Orden orden) {

        return service.crearOrden(orden);

    }

    @GetMapping("/{id}")
    public Orden obtenerOrden(@PathVariable int id) {

        return service.obtenerOrden(id);
    }

}
