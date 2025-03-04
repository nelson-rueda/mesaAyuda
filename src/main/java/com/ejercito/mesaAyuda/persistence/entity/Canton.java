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
import javax.persistence.Id;
import javax.persistence.Table;
import javax.persistence.Temporal;
import javax.persistence.TemporalType;
import javax.persistence.Transient;

/**
 *
 * @author ciro.mora
 */
@Entity
@Table(name = "CANTON")

public class Canton implements Serializable {

    private static final long serialVersionUID = 1L;
    // @Max(value=?)  @Min(value=?)//if you know range of your decimal fields consider using these annotations to enforce field validation
    @Id
    @Basic(optional = false)
    @Column(name = "UNDE_CONSECUTIVO")
    private Long undeConsecutivo;
    @Column(name = "UNDE_FUERZA")
    private Integer undeFuerza;
    @Column(name = "SIGLA")
    private String sigla;
    @Column(name = "DESCRIPCION")
    private String descripcion;
    @Column(name = "ESTADO")
    private boolean estado;
    @Column(name = "USUARIO_CREA")
    private String usuarioCrea;
    @Column(name = "USUARIO_MODIFICA")
    private String usuarioModifica;
    @Column(name = "FECHA_CREA")
    @Temporal(TemporalType.TIMESTAMP)
    private Date fechaCrea;
    @Column(name = "FECHA_MODIFICA")
    @Temporal(TemporalType.TIMESTAMP)
    private Date fechaModifica;

    public Canton() {
    }

    public Canton(Long undeConsecutivo) {
        this.undeConsecutivo = undeConsecutivo;
    }

    public Long getUndeConsecutivo() {
        return undeConsecutivo;
    }

    public void setUndeConsecutivo(Long undeConsecutivo) {
        this.undeConsecutivo = undeConsecutivo;
    }

    public Integer getUndeFuerza() {
        return undeFuerza;
    }

    public void setUndeFuerza(Integer undeFuerza) {
        this.undeFuerza = undeFuerza;
    }

    public String getSigla() {
        return sigla;
    }

    public void setSigla(String sigla) {
        this.sigla = sigla;
    }

    public String getDescripcion() {
        return descripcion;
    }

    public void setDescripcion(String descripcion) {
        this.descripcion = descripcion;
    }

    public String getUsuarioCrea() {
        return usuarioCrea;
    }

    public void setUsuarioCrea(String usuarioCrea) {
        this.usuarioCrea = usuarioCrea;
    }

    public String getUsuarioModifica() {
        return usuarioModifica;
    }

    public void setUsuarioModifica(String usuarioModifica) {
        this.usuarioModifica = usuarioModifica;
    }

    public Date getFechaCrea() {
        return fechaCrea;
    }

    public void setFechaCrea(Date fechaCrea) {
        this.fechaCrea = fechaCrea;
    }

    public Date getFechaModifica() {
        return fechaModifica;
    }

    public void setFechaModifica(Date fechaModifica) {
        this.fechaModifica = fechaModifica;
    }

    @Override
    public int hashCode() {
        int hash = 0;
        hash += (undeConsecutivo != null ? undeConsecutivo.hashCode() : 0);
        return hash;
    }

    @Override
    public boolean equals(Object object) {
        // TODO: Warning - this method won't work in the case the id fields are not set
        if (!(object instanceof Canton)) {
            return false;
        }
        Canton other = (Canton) object;
        if ((this.undeConsecutivo == null && other.undeConsecutivo != null) || (this.undeConsecutivo != null && !this.undeConsecutivo.equals(other.undeConsecutivo))) {
            return false;
        }
        return true;
    }

    @Override
    public String toString() {
        return "co.mil.ejercito.getde.mesa.entidades.Canton[ undeConsecutivo=" + undeConsecutivo + " ]";
    }

    public boolean isEstado() {
        return estado;
    }

    public void setEstado(boolean estado) {
        this.estado = estado;
    }

    @Transient
    public String getDescripcionEstado() {
        return (this.estado) ? "SI" : "NO";
    }
}
