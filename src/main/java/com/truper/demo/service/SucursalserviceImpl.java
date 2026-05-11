package com.truper.demo.service;

import org.springframework.stereotype.Service;

import com.truper.demo.entity.Sucursal;
import com.truper.demo.repository.SucursalRepository;

@Service
public class SucursalserviceImpl implements SucursalService{

    SucursalRepository repository;

    public Sucursal crearSucursal() {

        Sucursal sucursal1 = new Sucursal();
        sucursal1.setNombre("CDMX");

        repository.save(sucursal1);

        return sucursal1;
        
    }

}
