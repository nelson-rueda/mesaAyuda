/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.ejercito.mesaAyuda.persistence.entity;

import java.io.Serializable;
import java.math.BigInteger;
import java.util.List;
import javax.persistence.Basic;
import javax.persistence.Column;
import javax.persistence.EmbeddedId;
import javax.persistence.Entity;
import javax.persistence.JoinColumn;
import javax.persistence.ManyToOne;
import javax.persistence.OneToMany;
import javax.persistence.Table;
import javax.xml.bind.annotation.XmlTransient;

/**
 *
 * @author nelson.rueda
 */
@Entity
@Table(name = "VMW_UNIDADES_STH")
public class VmwUnidadesSth implements Serializable {

    private static final long serialVersionUID = 1L;
    @EmbeddedId
    protected VmwUnidadesSthPK vmwUnidadesSthPK;
    @Basic(optional = false)
    @Column(name = "DESCRIPCION_DEPENDENCIA")
    private String descripcionDependencia;
    @Basic(optional = false)
    @Column(name = "VIGENTE")
    private String vigente;
    @Basic(optional = false)
    @Column(name = "NIVEL_JERARQUICO")
    private String nivelJerarquico;
    @Basic(optional = false)
    @Column(name = "NIVEL_ORGANIZACIONAL")
    private BigInteger nivelOrganizacional;
    @Basic(optional = false)
    @Column(name = "NIVEL_FUNCIONAL")
    private String nivelFuncional;
    @Column(name = "LUGE_CODIGO")
    private Integer lugeCodigo;
    @Column(name = "UNDE_CONSECUTIVO")
    private BigInteger undeConsecutivo;
    @OneToMany(mappedBy = "unidadLaborando")
    private List<Empleado> empleadoList;
        
    @JoinColumn(name = "ID_SIGLA", referencedColumnName = "ID_SIGLA")
    @ManyToOne
    private VmwSiglasSth idSigla;

    @OneToMany(mappedBy = "vmwUnidadesSth")
    private List<AreaDepenXUnidad> areaDepenXUnidadList;

    public VmwUnidadesSth() {
    }

    public VmwUnidadesSth(VmwUnidadesSthPK vmwUnidadesSthPK) {
        this.vmwUnidadesSthPK = vmwUnidadesSthPK;
    }

    public VmwUnidadesSth(VmwUnidadesSthPK vmwUnidadesSthPK, String descripcionDependencia, String vigente, String nivelJerarquico, BigInteger nivelOrganizacional, String nivelFuncional) {
        this.vmwUnidadesSthPK = vmwUnidadesSthPK;
        this.descripcionDependencia = descripcionDependencia;
        this.vigente = vigente;
        this.nivelJerarquico = nivelJerarquico;
        this.nivelOrganizacional = nivelOrganizacional;
        this.nivelFuncional = nivelFuncional;
    }

    public VmwUnidadesSth(Integer fuerza, BigInteger consecutivo) {
        this.vmwUnidadesSthPK = new VmwUnidadesSthPK(fuerza, consecutivo);
    }

    public VmwUnidadesSthPK getVmwUnidadesSthPK() {
        return vmwUnidadesSthPK;
    }

    public void setVmwUnidadesSthPK(VmwUnidadesSthPK vmwUnidadesSthPK) {
        this.vmwUnidadesSthPK = vmwUnidadesSthPK;
    }

    public String getDescripcionDependencia() {
        return descripcionDependencia;
    }

    public void setDescripcionDependencia(String descripcionDependencia) {
        this.descripcionDependencia = descripcionDependencia;
    }

    public String getVigente() {
        return vigente;
    }

    public void setVigente(String vigente) {
        this.vigente = vigente;
    }

    public String getNivelJerarquico() {
        return nivelJerarquico;
    }

    public void setNivelJerarquico(String nivelJerarquico) {
        this.nivelJerarquico = nivelJerarquico;
    }

    public BigInteger getNivelOrganizacional() {
        return nivelOrganizacional;
    }

    public void setNivelOrganizacional(BigInteger nivelOrganizacional) {
        this.nivelOrganizacional = nivelOrganizacional;
    }

    public String getNivelFuncional() {
        return nivelFuncional;
    }

    public void setNivelFuncional(String nivelFuncional) {
        this.nivelFuncional = nivelFuncional;
    }

    public Integer getLugeCodigo() {
        return lugeCodigo;
    }

    public void setLugeCodigo(Integer lugeCodigo) {
        this.lugeCodigo = lugeCodigo;
    }

    public BigInteger getUndeConsecutivo() {
        return undeConsecutivo;
    }

    public void setUndeConsecutivo(BigInteger undeConsecutivo) {
        this.undeConsecutivo = undeConsecutivo;
    }

    @XmlTransient
    public List<Empleado> getEmpleadoList() {
        return empleadoList;
    }

    public void setEmpleadoList(List<Empleado> empleadoList) {
        this.empleadoList = empleadoList;
    }

    public VmwSiglasSth getIdSigla() {
        return idSigla;
    }

    public void setIdSigla(VmwSiglasSth idSigla) {
        this.idSigla = idSigla;
    }

    @Override
    public int hashCode() {
        int hash = 0;
        hash += (vmwUnidadesSthPK != null ? vmwUnidadesSthPK.hashCode() : 0);
        return hash;
    }

    @Override
    public boolean equals(Object object) {
        // TODO: Warning - this method won't work in the case the id fields are not set
        if (!(object instanceof VmwUnidadesSth)) {
            return false;
        }
        VmwUnidadesSth other = (VmwUnidadesSth) object;
        if ((this.vmwUnidadesSthPK == null && other.vmwUnidadesSthPK != null) || (this.vmwUnidadesSthPK != null && !this.vmwUnidadesSthPK.equals(other.vmwUnidadesSthPK))) {
            return false;
        }
        return true;
    }

    @Override
    public String toString() {
        return "co.mil.ejercito.getde.mesa.entidades.VmwUnidadesSth[ vmwUnidadesSthPK=" + vmwUnidadesSthPK + " ]";
    }

    @XmlTransient
    public List<AreaDepenXUnidad> getAreaDepenXUnidadList() {
        return areaDepenXUnidadList;
    }

    public void setAreaDepenXUnidadList(List<AreaDepenXUnidad> areaDepenXUnidadList) {
        this.areaDepenXUnidadList = areaDepenXUnidadList;
    }

}
