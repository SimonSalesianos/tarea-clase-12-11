package com.trianasalesianos.tarea2.mapper;

import com.trianasalesianos.tarea2.dto.ProductoDTO;
import com.trianasalesianos.tarea2.model.Producto;
import lombok.experimental.UtilityClass;

@UtilityClass
public class ProductoMapper {

    public ProductoDTO toDto(Producto producto){

        if(producto == null) return null;

        return new ProductoDTO(
                producto.getId(),
                producto.getDescripcion(),
                producto.getUsername(),
                producto.getPvp(),
                producto.getImagenes(),
                producto.getCategoria()
        );
    }

    public Producto toEntify(ProductoDTO dto){

        if (dto == null) return null;

        return Producto.builder()
                .id(dto.id())
                .username(dto.username())
                .descripcion(dto.descripcion())
                .pvp(dto.pvp())
                .imagenes(dto.imagenes())
                .categoria(dto.categoria())
                .build();
    }


}
