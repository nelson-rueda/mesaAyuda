package com.ejercito.mesaAyuda.persistence.dao;

import com.ejercito.mesaAyuda.domain.dto.EmpleadoDto;
import com.ejercito.mesaAyuda.domain.dto.VwEmpleadoSiathOldDto;
import com.ejercito.mesaAyuda.domain.enums.EstadoEmpleadoEnum;
import com.ejercito.mesaAyuda.persistence.entity.Empleado;
import com.ejercito.mesaAyuda.persistence.entity.VwEmpleadosSiathOld;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

@Component
public class EmpleadoDao {
    @Autowired
    private GradoDao gradoDao;
    @Autowired
    private UsuarioDao usuarioDao;
    @Autowired
    private VmwUnidadesDao vmwUnidadesDao;

    public Empleado empleado(EmpleadoDto empleadoDto) {
        Empleado empleado = new Empleado();
        //empleado.setIdSiath(String.valueOf(vwEmpleadosSiathOld.getIdSiath()));
        empleado.setNombres(empleadoDto.getNombres().toUpperCase());
        empleado.setApellidos(empleadoDto.getApellidos().toUpperCase());
        empleado.setIdentificacion(empleadoDto.getIdentificacion());
        empleado.setEmailPersonal(empleadoDto.getEmailPersonal().toUpperCase());
        empleado.setCorreoMesa(empleadoDto.getCorreoMesa().toUpperCase());
        empleado.setNotCorreoPer(empleadoDto.isNotCorreoPer());
        empleado.setActivo(empleadoDto.getActivo());
        empleado.setEstadoEmpleado(EstadoEmpleadoEnum.PEND_ACTIVACION.getEstado());
        empleado.setTelefono(empleadoDto.getTelefono());
        if (empleadoDto.getGradoFk() != null) {
            empleado.setGradoFk(gradoDao.grado(empleadoDto.getGradoFk()));
        }
        if (empleadoDto.getUnidadSoporte() != null && empleadoDto.getUnidadLaborando() != null) {
            empleado.setUnidadLaborando(vmwUnidadesDao.vmwUnidadesSth(empleadoDto.getUnidadLaborando()));
            empleado.setUnidadSoporte(vmwUnidadesDao.vmwUnidadesSth(empleadoDto.getUnidadSoporte()));
        } else {
            empleado.setUnidadLaborando(vmwUnidadesDao.vmwUnidadesSth(empleadoDto.getUnidadLaborando()));
            empleado.setUnidadSoporte(vmwUnidadesDao.vmwUnidadesSth(empleadoDto.getUnidadLaborando()));
        }

        return empleado;
    }

    public EmpleadoDto empleadoDto(Empleado empleado) {
        EmpleadoDto empleadoDto = new EmpleadoDto();
        empleadoDto.setId(empleado.getId());
        empleadoDto.setIdSiath(empleado.getIdSiath());
        empleadoDto.setNombres(empleado.getNombres());
        empleadoDto.setApellidos(empleado.getApellidos());
        empleadoDto.setEstadoEmpleado(empleado.getEstadoEmpleado());
        empleadoDto.setActivo(empleado.getActivo());
        empleadoDto.setIdentificacion(empleado.getIdentificacion());
        empleadoDto.setEmailPersonal(empleado.getEmailPersonal());
        empleadoDto.setCorreoMesa(empleado.getCorreoMesa());
        empleadoDto.setNotCorreoPer(empleado.getNotCorreoPer());
        empleadoDto.setTelefono(empleado.getTelefono());
        empleadoDto.setNombreCompleto(empleado.getNombres() + " " + empleado.getApellidos());
        if (empleado.getGradoFk() != null) {
            empleadoDto.setGradoFk(gradoDao.gradoDto(empleado.getGradoFk()));
        }
        if (empleado.getUnidadLaborando() != null) {
            empleadoDto.setUnidadLaborando(vmwUnidadesDao.vmwUnidadesSthDto(empleado.getUnidadLaborando()));
        }
        if (empleado.getUnidadSoporte() != null) {
            empleadoDto.setUnidadSoporte(vmwUnidadesDao.vmwUnidadesSthDto(empleado.getUnidadSoporte()));
        }
        if (empleado.getUsuario() != null) {
            empleadoDto.setUsuarioDto(usuarioDao.usuarioDtoSimple(empleado.getUsuario()));
        }
        return empleadoDto;
    }

    public EmpleadoDto empleadoDtoDepurado(Empleado empleado) {
        EmpleadoDto empleadoDto = new EmpleadoDto();
        empleadoDto.setIdSiath(empleado.getIdSiath());
        empleadoDto.setNombres(empleado.getNombres());
        empleadoDto.setApellidos(empleado.getApellidos());
        empleadoDto.setIdentificacion(empleado.getIdentificacion());
        if (empleado.getGradoFk() != null) {
            empleadoDto.setGradoFk(gradoDao.gradoDto(empleado.getGradoFk()));
        }
        if (empleado.getUnidadLaborando() != null) {
            empleadoDto.setUnidadLaborando(vmwUnidadesDao.vmwUnidadesSthDto(empleado.getUnidadLaborando()));
        }
        return empleadoDto;
    }

    /**
     * Metodo encargado de convertir un empleadoSiath a EmpleadoDto
     *
     * @param vwEmpleadoSiathOldDto
     * @return EmpleadoDto
     */
    public EmpleadoDto empleadoDto(VwEmpleadoSiathOldDto vwEmpleadoSiathOldDto) {
        EmpleadoDto empleadoDto = new EmpleadoDto();
        empleadoDto.setNombres(vwEmpleadoSiathOldDto.getNombres().toUpperCase());
        empleadoDto.setApellidos(vwEmpleadoSiathOldDto.getApellidos().toUpperCase());
        empleadoDto.setIdentificacion(vwEmpleadoSiathOldDto.getIdentificacion().toString());
        empleadoDto.setEmailPersonal(vwEmpleadoSiathOldDto.getEmail());
        empleadoDto.setCorreoMesa(vwEmpleadoSiathOldDto.getEmailInstitucional());
        return empleadoDto;
    }

    public EmpleadoDto empleadoDtoAll(Empleado empleado) {
        EmpleadoDto empleadoDto = new EmpleadoDto();
        empleadoDto.setId(empleado.getId());
        empleadoDto.setNombres(empleado.getNombres().toUpperCase());
        empleadoDto.setApellidos(empleado.getApellidos().toUpperCase());
        empleadoDto.setIdentificacion(empleado.getIdentificacion());
        if (empleado.getCorreoMesa()!=null){
            empleadoDto.setCorreoMesa(empleado.getCorreoMesa().toLowerCase());
        }
        empleadoDto.setActivo(empleado.getActivo());
        empleadoDto.setTelefono(empleado.getTelefono());
        if (empleado.getGradoFk() != null) {
            empleadoDto.setGradoFk(gradoDao.gradoDto(empleado.getGradoFk()));
        }
        if (empleado.getUnidadLaborando() != null) {
            empleadoDto.setUnidadLaborando(vmwUnidadesDao.vmwUnidadesSthDto(empleado.getUnidadLaborando()));
        }
        if (empleado.getUnidadSoporte() != null) {
            empleadoDto.setUnidadSoporte(vmwUnidadesDao.vmwUnidadesSthDto(empleado.getUnidadSoporte()));
        }
        if (empleado.getUsuario() != null) {
            empleadoDto.setUsuarioDto(usuarioDao.usuarioDtoSimple(empleado.getUsuario()));
        }
        return empleadoDto;
    }
}
