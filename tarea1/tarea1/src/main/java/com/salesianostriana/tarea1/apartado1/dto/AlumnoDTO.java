package com.salesianostriana.tarea1.apartado1.dto;


import com.salesianostriana.tarea1.apartado1.model.Curso;
import com.salesianostriana.tarea1.apartado1.model.Direccion;


import java.time.LocalDateTime;




public record AlumnoDTO(Long id, String nombre, String email, Direccion direccion, Curso curso) {}
