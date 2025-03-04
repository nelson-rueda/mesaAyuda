/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.ejercito.mesaAyuda.persistence.entity;

import java.io.Serializable;
import java.math.BigDecimal;
import java.util.List;
import javax.persistence.Basic;
import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.OneToMany;
import javax.persistence.Table;
import javax.xml.bind.annotation.XmlTransient;

/**
 *
 * @author nelson.rueda
 */
@Entity
@Table(name = "VMW_SIGLAS_STH")

public class VmwSiglasSth implements Serializable {

    private static final long serialVersionUID = 1L;
    // @Max(value=?)  @Min(value=?)//if you know range of your decimal fields consider using these annotations to enforce field validation
    @Id
    @Basic(optional = false)
    @Column(name = "ID_SIGLA")
    private BigDecimal idSigla;
    @Basic(optional = false)
    @Column(name = "SIGLA")
    private String sigla;
    @OneToMany(mappedBy = "idSigla")
    private List<VmwUnidadesSth> vmwUnidadesSthList;

    public VmwSiglasSth() {
    }

    public VmwSiglasSth(BigDecimal idSigla) {
        this.idSigla = idSigla;
    }

    public VmwSiglasSth(BigDecimal idSigla, String sigla) {
        this.idSigla = idSigla;
        this.sigla = sigla;
    }

    public BigDecimal getIdSigla() {
        return idSigla;
    }

    public void setIdSigla(BigDecimal idSigla) {
        this.idSigla = idSigla;
    }

    public String getSigla() {
        return sigla;
    }

    public void setSigla(String sigla) {
        this.sigla = sigla;
    }

    @XmlTransient
    public List<VmwUnidadesSth> getVmwUnidadesSthList() {
        return vmwUnidadesSthList;
    }

    public void setVmwUnidadesSthList(List<VmwUnidadesSth> vmwUnidadesSthList) {
        this.vmwUnidadesSthList = vmwUnidadesSthList;
    }

    @Override
    public int hashCode() {
        int hash = 0;
        hash += (idSigla != null ? idSigla.hashCode() : 0);
        return hash;
    }

    @Override
    public boolean equals(Object object) {
        // TODO: Warning - this method won't work in the case the id fields are not set
        if (!(object instanceof VmwSiglasSth)) {
            return false;
        }
        VmwSiglasSth other = (VmwSiglasSth) object;
        if ((this.idSigla == null && other.idSigla != null) || (this.idSigla != null && !this.idSigla.equals(other.idSigla))) {
            return false;
        }
        return true;
    }

    @Override
    public String toString() {
        return "co.mil.ejercito.getde.mesa.entidades.VmwSiglasSth[ idSigla=" + idSigla + " ]";
    }
    
}
