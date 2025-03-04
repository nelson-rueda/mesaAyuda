/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.ejercito.mesaAyuda.persistence.entity;

import java.io.Serializable;
import java.math.BigDecimal;
import java.math.BigInteger;
import java.util.Date;
import javax.persistence.Basic;
import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;
import javax.persistence.Temporal;
import javax.persistence.TemporalType;

/**
 *
 * @author nelson.rueda
 */
@Entity
@Table(name = "VW_EMPLEADOS_SIATH")
public class VwEmpleadosSiath implements Serializable {

    private static final long serialVersionUID = 1L;
    @Id
    @Basic(optional = false)
    @Column(name = "ID_SIATH")
    private BigInteger idSiath;
    @Column(name = "NOMBRES")
    private String nombres;
    @Basic(optional = false)
    @Column(name = "APELLIDOS")
    private String apellidos;
    @Column(name = "GRAD_ALFABETICO")
    private String gradAlfabetico;
    @Column(name = "ARCU_ID_ARMA_CUERPO")
    private BigInteger arcuIdArmaCuerpo;
    @Basic(optional = false)
    @Column(name = "IDENTIFICACION")
    private BigDecimal identificacion;
    @Column(name = "FECHA_ACTUALIZA")
    @Temporal(TemporalType.TIMESTAMP)
    private Date fechaActualiza;
    // @Pattern(regexp="[a-z0-9!#$%&'*+/=?^_`{|}~-]+(?:\\.[a-z0-9!#$%&'*+/=?^_`{|}~-]+)*@(?:[a-z0-9](?:[a-z0-9-]*[a-z0-9])?\\.)+[a-z0-9](?:[a-z0-9-]*[a-z0-9])?", message="Invalid email")//if the field contains email address consider using this annotation to enforce field validation
    @Column(name = "EMAIL")
    private String email;
    @Column(name = "EMAIL_INSTITUCIONAL")
    private String emailInstitucional;
    @Column(name = "TELEFONO")
    private BigInteger telefono;
    @Basic(optional = false)
    @Column(name = "UNDE_FUERZA")
    private Integer undeFuerza;
    @Basic(optional = false)
    @Column(name = "UNDE_CONSECUTIVO")
    private BigInteger undeConsecutivo;
    @Column(name = "SIGLA_LABORANDO")
    private String siglaLaborando;
    @Basic(optional = false)
    @Column(name = "SEXO")
    private String sexo;
    @Basic(optional = false)
    @Column(name = "ESTADO_EMPLEADO")
    private String estadoEmpleado;
    @Basic(optional = false)
    @Column(name = "ACTIVO")
    private String activo;

    public VwEmpleadosSiath() {
    }

    public BigInteger getIdSiath() {
        return idSiath;
    }

    public void setIdSiath(BigInteger idSiath) {
        this.idSiath = idSiath;
    }

    public String getNombres() {
        return nombres;
    }

    public void setNombres(String nombres) {
        this.nombres = nombres;
    }

    public String getApellidos() {
        return apellidos;
    }

    public void setApellidos(String apellidos) {
        this.apellidos = apellidos;
    }

    public String getGradAlfabetico() {
        return gradAlfabetico;
    }

    public void setGradAlfabetico(String gradAlfabetico) {
        this.gradAlfabetico = gradAlfabetico;
    }

    public BigInteger getArcuIdArmaCuerpo() {
        return arcuIdArmaCuerpo;
    }

    public void setArcuIdArmaCuerpo(BigInteger arcuIdArmaCuerpo) {
        this.arcuIdArmaCuerpo = arcuIdArmaCuerpo;
    }

    public BigDecimal getIdentificacion() {
        return identificacion;
    }

    public void setIdentificacion(BigDecimal identificacion) {
        this.identificacion = identificacion;
    }

    public Date getFechaActualiza() {
        return fechaActualiza;
    }

    public void setFechaActualiza(Date fechaActualiza) {
        this.fechaActualiza = fechaActualiza;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getEmailInstitucional() {
        return emailInstitucional;
    }

    public void setEmailInstitucional(String emailInstitucional) {
        this.emailInstitucional = emailInstitucional;
    }

    public BigInteger getTelefono() {
        return telefono;
    }

    public void setTelefono(BigInteger telefono) {
        this.telefono = telefono;
    }

    public Integer getUndeFuerza() {
        return undeFuerza;
    }

    public void setUndeFuerza(Integer undeFuerza) {
        this.undeFuerza = undeFuerza;
    }

    public BigInteger getUndeConsecutivo() {
        return undeConsecutivo;
    }

    public void setUndeConsecutivo(BigInteger undeConsecutivo) {
        this.undeConsecutivo = undeConsecutivo;
    }

    public String getSiglaLaborando() {
        return siglaLaborando;
    }

    public void setSiglaLaborando(String siglaLaborando) {
        this.siglaLaborando = siglaLaborando;
    }

    public String getSexo() {
        return sexo;
    }

    public void setSexo(String sexo) {
        this.sexo = sexo;
    }

    public String getEstadoEmpleado() {
        return estadoEmpleado;
    }

    public void setEstadoEmpleado(String estadoEmpleado) {
        this.estadoEmpleado = estadoEmpleado;
    }

    public String getActivo() {
        return activo;
    }

    public void setActivo(String activo) {
        this.activo = activo;
    }
    
}
