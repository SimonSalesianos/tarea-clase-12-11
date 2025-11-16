package com.trianasalesianos.tarea2.model;

import lombok.*;

import java.util.List;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Producto {

    private Long id;

    private String username;
    private String descripcion;
    private double pvp;
    private List<String> imagenes;
    private Categoria categoria;




}
