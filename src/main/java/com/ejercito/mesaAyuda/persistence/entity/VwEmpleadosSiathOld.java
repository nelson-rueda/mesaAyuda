
package com.ejercito.mesaAyuda.persistence.entity;

import com.ejercito.mesaAyuda.domain.dto.VwEmpleadoSiathOldDto;
import lombok.Data;

import java.io.Serializable;
import java.math.BigDecimal;
import java.math.BigInteger;
import java.util.Date;
import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;

/**
 *
 * @author nelson.rueda
 */
@Data
@Entity
@Table(name = "VW_EMPLEADOS_SIATH_OLD")

public class VwEmpleadosSiathOld implements Serializable {

    private static final long serialVersionUID = 1L;
    @Id
    @Column(name = "ID_SIATH")
    private BigDecimal idSiath;
    @Column(name = "NOMBRES")
    private String nombres;
    @Column(name = "APELLIDOS")
    private String apellidos;
    @Column(name = "GRAD_ALFABETICO")
    private String gradAlfabetico;
    @Column(name = "ARCU_ID_ARMA_CUERPO")
    private BigInteger arcuIdArmaCuerpo;
    @Column(name = "IDENTIFICACION")
    private Long identificacion;
    @Column(name = "FECHA_ACTUALIZA")
    private Date fechaActualiza;
    @Column(name = "EMAIL")
    private String email;
    @Column(name = "EMAIL_INSTITUCIONAL")
    private String emailInstitucional;
    @Column(name = "TELEFONO")
    private BigInteger telefono;
    @Column(name = "UNDE_FUERZA")
    private Integer undeFuerza;
    @Column(name = "UNDE_CONSECUTIVO")
    private BigInteger undeConsecutivo;
    @Column(name = "SIGLA_LABORANDO")
    private String siglaLaborando;
    @Column(name = "SEXO")
    private String sexo;
    @Column(name = "ESTADO_EMPLEADO")
    private String estadoEmpleado;
    @Column(name = "ACTIVO")
    private String activo;

    public VwEmpleadoSiathOldDto toDto() {
        VwEmpleadoSiathOldDto vwEmpleadoSiathOldDto = new VwEmpleadoSiathOldDto();
        vwEmpleadoSiathOldDto.setIdSiath(this.idSiath);
        vwEmpleadoSiathOldDto.setIdentificacion(this.identificacion);
        vwEmpleadoSiathOldDto.setNombres(this.nombres);
        vwEmpleadoSiathOldDto.setApellidos(this.apellidos);
        vwEmpleadoSiathOldDto.setTelefono(this.telefono);
        vwEmpleadoSiathOldDto.setGradAlfabetico(this.gradAlfabetico);
        vwEmpleadoSiathOldDto.setActivo(this.activo);
        vwEmpleadoSiathOldDto.setEmail(this.email);
        vwEmpleadoSiathOldDto.setEmailInstitucional(this.emailInstitucional);
        vwEmpleadoSiathOldDto.setSexo(this.sexo);
        vwEmpleadoSiathOldDto.setEstadoEmpleado(this.estadoEmpleado);
        return vwEmpleadoSiathOldDto;
    }

}
