package com.truper.demo.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;


@Entity
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Table(name = "productos")
public class Producto {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "producto_id")
    private Integer producto_id;

    @ManyToOne
    @JoinColumn(name = "orden_id", nullable= false)
    private Orden orden;

    @Column(name = "codigo", nullable = false)
    private String codigo;

    @Column(name = "descripciom", nullable = false)
    private String descripcion;

    @Column(name = "precio", nullable = false)
    private Double precio;

}
