package com.salesianostriana.tarea1.apartado1.model;


import lombok.*;


@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Alumno {




    private Long id;
    private String nombre;
    private String email;
    private Direccion direccion;
    private Curso curso;


}
