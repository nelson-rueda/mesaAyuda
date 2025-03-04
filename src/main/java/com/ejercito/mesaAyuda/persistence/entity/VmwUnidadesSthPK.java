/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.ejercito.mesaAyuda.persistence.entity;

import java.io.Serializable;
import java.math.BigInteger;
import javax.persistence.Basic;
import javax.persistence.Column;
import javax.persistence.Embeddable;

/**
 *
 * @author nelson.rueda
 */
@Embeddable
public class VmwUnidadesSthPK implements Serializable {

    @Basic(optional = false)
    @Column(name = "FUERZA")
    private Integer fuerza;
    @Basic(optional = false)
    @Column(name = "CONSECUTIVO")
    private BigInteger consecutivo;

    public VmwUnidadesSthPK() {
    }

    public VmwUnidadesSthPK(Integer fuerza, BigInteger consecutivo) {
        this.fuerza = fuerza;
        this.consecutivo = consecutivo;
    }

    public Integer getFuerza() {
        return fuerza;
    }

    public void setFuerza(Integer fuerza) {
        this.fuerza = fuerza;
    }

    public BigInteger getConsecutivo() {
        return consecutivo;
    }

    public void setConsecutivo(BigInteger consecutivo) {
        this.consecutivo = consecutivo;
    }

    @Override
    public int hashCode() {
        int hash = 0;
        hash += (fuerza != null ? fuerza.hashCode() : 0);
        hash += (consecutivo != null ? consecutivo.hashCode() : 0);
        return hash;
    }

    @Override
    public boolean equals(Object object) {
        // TODO: Warning - this method won't work in the case the id fields are not set
        if (!(object instanceof VmwUnidadesSthPK)) {
            return false;
        }
        VmwUnidadesSthPK other = (VmwUnidadesSthPK) object;
        if ((this.fuerza == null && other.fuerza != null) || (this.fuerza != null && !this.fuerza.equals(other.fuerza))) {
            return false;
        }
        if ((this.consecutivo == null && other.consecutivo != null) || (this.consecutivo != null && !this.consecutivo.equals(other.consecutivo))) {
            return false;
        }
        return true;
    }

    @Override
    public String toString() {
        return "co.mil.ejercito.getde.mesa.entidades.VmwUnidadesSthPK[ fuerza=" + fuerza + ", consecutivo=" + consecutivo + " ]";
    }
    
}
