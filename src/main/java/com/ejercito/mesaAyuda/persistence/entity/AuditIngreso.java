/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.ejercito.mesaAyuda.persistence.entity;

import java.io.Serializable;
import java.util.Date;
import javax.persistence.Basic;
import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.SequenceGenerator;
import javax.persistence.Table;
import javax.persistence.Temporal;
import javax.persistence.TemporalType;

/**
 *
 * @author ciro.mora
 */
@Entity
@Table(name = "AUDIT_INGRESO")

public class AuditIngreso implements Serializable {

    private static final long serialVersionUID = 1L;
    @Id
    @Basic(optional = false)

     @GeneratedValue(generator = "SEQ_AUDIT_INGRESO", strategy = GenerationType.SEQUENCE)
    @SequenceGenerator(name="SEQ_AUDIT_INGRESO",sequenceName = "SEQ_AUDIT_INGRESO",allocationSize = 1)
    @Column(name = "ID")
    private Long id;
    @Column(name = "FECHA")
    @Temporal(TemporalType.TIMESTAMP)
    private Date fecha;
    @Column(name = "USUARIO")
    private String usuario;
    @Column(name = "IP")
    private String ip;
    @Column(name = "MAC")
    private String mac;

    @Column(name = "IDENTIFICACION_USUARIO")
    private String identificacionUsuario;
    @Column(name = "UNDE_SIGLA")
    private String undeSigla;
    @Column(name = "UNDE_NOMBRE")
    private String undeNombre;

    public AuditIngreso() {
    }

    public AuditIngreso(Long id) {
        this.id = id;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public Date getFecha() {
        return fecha;
    }

    public void setFecha(Date fecha) {
        this.fecha = fecha;
    }

    public String getUsuario() {
        return usuario;
    }

    public void setUsuario(String usuario) {
        this.usuario = usuario;
    }

    public String getIp() {
        return ip;
    }

    public void setIp(String ip) {
        this.ip = ip;
    }

    public String getMac() {
        return mac;
    }

    public void setMac(String mac) {
        this.mac = mac;
    }

    public String getIdentificacionUsuario() {
        return identificacionUsuario;
    }

    public void setIdentificacionUsuario(String identificacionUsuario) {
        this.identificacionUsuario = identificacionUsuario;
    }

    public String getUndeSigla() {
        return undeSigla;
    }

    public void setUndeSigla(String undeSigla) {
        this.undeSigla = undeSigla;
    }

    public String getUndeNombre() {
        return undeNombre;
    }

    public void setUndeNombre(String undeNombre) {
        this.undeNombre = undeNombre;
    }

    @Override
    public int hashCode() {
        int hash = 0;
        hash += (id != null ? id.hashCode() : 0);
        return hash;
    }

    @Override
    public boolean equals(Object object) {
        // TODO: Warning - this method won't work in the case the id fields are not set
        if (!(object instanceof AuditIngreso)) {
            return false;
        }
        AuditIngreso other = (AuditIngreso) object;
        if ((this.id == null && other.id != null) || (this.id != null && !this.id.equals(other.id))) {
            return false;
        }
        return true;
    }

    @Override
    public String toString() {
        return "co.mil.ejercito.getde.mesa.entidades.AuditIngreso[ id=" + id + " ]";
    }
    
}
