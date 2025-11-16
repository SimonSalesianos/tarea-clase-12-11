package com.trianasalesianos.tarea2.dto;

import com.trianasalesianos.tarea2.model.Categoria;

import java.util.List;

public record ProductoDTO(Long id, String username, String descripcion, double pvp,  List<String> imagenes,
         Categoria categoria) {}
