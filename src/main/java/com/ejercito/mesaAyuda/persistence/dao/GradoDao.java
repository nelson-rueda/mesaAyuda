package com.ejercito.mesaAyuda.persistence.dao;


import com.ejercito.mesaAyuda.domain.dto.GradoDto;
import com.ejercito.mesaAyuda.persistence.entity.Grado;
import org.springframework.stereotype.Component;

@Component
public class GradoDao {

    public GradoDto gradoDto (Grado grado) {
        GradoDto gradoDto = new GradoDto();
        gradoDto.setId(grado.getId());
        gradoDto.setNombre(grado.getNombre());
        gradoDto.setDescripcion(grado.getDescripcion());
        gradoDto.setCategoria(grado.getCategoria());
        return gradoDto;
    }

    public Grado grado (GradoDto gradoDto) {
        Grado grado = new Grado();
        grado.setId(gradoDto.getId());
        grado.setNombre(gradoDto.getNombre());
        grado.setDescripcion(gradoDto.getDescripcion());
        return grado;
    }
}
