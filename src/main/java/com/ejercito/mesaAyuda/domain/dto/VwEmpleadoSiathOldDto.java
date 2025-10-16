package com.ejercito.mesaAyuda.domain.dto;

import com.ejercito.mesaAyuda.persistence.entity.VwEmpleadosSiathOld;
import lombok.Data;

import java.math.BigDecimal;
import java.math.BigInteger;
import java.util.Date;

@Data
public class VwEmpleadoSiathOldDto {

    private BigDecimal idSiath;
    private String nombres;
    private String apellidos;
    private String gradAlfabetico;
    private BigInteger arcuIdArmaCuerpo;
    private Long identificacion;
    private Date fechaActualiza;
    private String email;
    private String emailInstitucional;
    private BigInteger telefono;
    private BigInteger undeFuerza;
    private BigInteger undeConsecutivo;
    private String siglaLaborando;
    private String sexo;
    private String estadoEmpleado;
    private String activo;
    private BigInteger unidadLaborando;
    private String direccion;


    public VwEmpleadosSiathOld toEntity() {
        VwEmpleadosSiathOld vwEmpleadosSiathOld = new VwEmpleadosSiathOld();
        vwEmpleadosSiathOld.setIdSiath(this.idSiath);
        vwEmpleadosSiathOld.setIdentificacion(this.identificacion);
        vwEmpleadosSiathOld.setNombres(this.nombres);
        vwEmpleadosSiathOld.setApellidos(this.apellidos);
        vwEmpleadosSiathOld.setTelefono(this.telefono);
        vwEmpleadosSiathOld.setGradAlfabetico(this.gradAlfabetico);
        vwEmpleadosSiathOld.setEmailInstitucional(this.emailInstitucional);
        return vwEmpleadosSiathOld;
    }

}
