package com.salesianostriana.tarea1.apartado1.mapper;


import com.salesianostriana.tarea1.apartado1.dto.AlumnoDTO;
import com.salesianostriana.tarea1.apartado1.model.Alumno;
import lombok.experimental.UtilityClass;


@UtilityClass
public class AlumnoMapper {


    public AlumnoDTO toDto(Alumno alumno) {
        if (alumno == null) return null;


        return new AlumnoDTO(
                alumno.getId(),
                alumno.getNombre(),
                alumno.getEmail(),
                alumno.getDireccion(),
                alumno.getCurso()


        );
    }


    public Alumno toEntity(AlumnoDTO dto) {
        if (dto == null) return null;


        return Alumno.builder()
                .id(dto.id())
                .nombre(dto.nombre())
                .email(dto.email())
                .curso(dto.curso())
                .build();
    }












}
