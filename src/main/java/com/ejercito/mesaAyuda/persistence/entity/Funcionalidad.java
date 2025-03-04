/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.ejercito.mesaAyuda.persistence.entity;

import java.io.Serializable;
import java.util.List;
import javax.persistence.Basic;
import javax.persistence.CascadeType;
import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.JoinColumn;
import javax.persistence.ManyToOne;
import javax.persistence.OneToMany;
import javax.persistence.SequenceGenerator;
import javax.persistence.Table;
import javax.persistence.Transient;
import javax.xml.bind.annotation.XmlTransient;

/**
 *
 * @author nelson.rueda
 */
@Entity
@Table(name = "FUNCIONALIDAD")

public class Funcionalidad implements Serializable {

    private static final long serialVersionUID = 1L;
    @Id
    @Basic(optional = false)
    @GeneratedValue(generator = "SEC_FUNCIONALIDAD", strategy = GenerationType.SEQUENCE)
    @SequenceGenerator(name = "SEC_FUNCIONALIDAD", sequenceName = "SEC_FUNCIONALIDAD", allocationSize = 1)
    @Column(name = "ID")
    private Integer id;
    @Column(name = "NOMBRE")
    private String nombre;
    @Column(name = "ORDEN")
    private Short orden;
    
    @Column(name = "ORDEN_PADRE")
    private Short ordenPadre;
    @Column(name = "DESCRIPCION")
    private String descripcion;
    @Column(name = "ICONO")
    private String icono;
    @Column(name = "URL")
    private String url;
    @Column(name = "ESTADO")
    private String estado;
    @OneToMany(mappedBy = "funcionalidadFk")
    private List<PermiteUrlFunciones> permiteUrlFuncionesList;
    @OneToMany(cascade = CascadeType.ALL, mappedBy = "funcionalidadFk")
    private List<FuncionalidadXRol> funcionalidadXRolList;
    @OneToMany(mappedBy = "funcionalidadPadreFk")
    private List<Funcionalidad> funcionalidadList;
    @JoinColumn(name = "FUNCIONALIDAD_PADRE_FK", referencedColumnName = "ID")
    @ManyToOne
    private Funcionalidad funcionalidadPadreFk;

    public Funcionalidad() {
    }

    public Funcionalidad(Integer id) {
        this.id = id;
    }

    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public Short getOrden() {
        return orden;
    }

    public void setOrden(Short orden) {
        this.orden = orden;
    }

    public String getDescripcion() {
        return descripcion;
    }

    public void setDescripcion(String descripcion) {
        this.descripcion = descripcion;
    }

    public String getIcono() {
        return icono;
    }

    public void setIcono(String icono) {
        this.icono = icono;
    }

    public String getUrl() {
        return url;
    }

    public void setUrl(String url) {
        this.url = url;
    }

    public String getEstado() {
        return estado;
    }

    public void setEstado(String estado) {
        this.estado = estado;
    }

    @XmlTransient
    public List<FuncionalidadXRol> getFuncionalidadXRolList() {
        return funcionalidadXRolList;
    }

    public void setFuncionalidadXRolList(List<FuncionalidadXRol> funcionalidadXRolList) {
        this.funcionalidadXRolList = funcionalidadXRolList;
    }

    @XmlTransient
    public List<Funcionalidad> getFuncionalidadList() {
        return funcionalidadList;
    }

    public void setFuncionalidadList(List<Funcionalidad> funcionalidadList) {
        this.funcionalidadList = funcionalidadList;
    }

    public Funcionalidad getFuncionalidadPadreFk() {
        return funcionalidadPadreFk;
    }

    public void setFuncionalidadPadreFk(Funcionalidad funcionalidadPadreFk) {
        this.funcionalidadPadreFk = funcionalidadPadreFk;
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
        if (!(object instanceof Funcionalidad)) {
            return false;
        }
        Funcionalidad other = (Funcionalidad) object;
        if ((this.id == null && other.id != null) || (this.id != null && !this.id.equals(other.id))) {
            return false;
        }
        return true;
    }

    @Override
    public String toString() {
        return "co.mil.ejercito.getde.mesa.entidades.Funcionalidad[ id=" + id + " ]";
    }

    @Transient
    public String getDescripcionActivo() {
        return (this.estado.equals("1")) ? "SI" : "NO";

    }

    public Short getOrdenPadre() {
        return ordenPadre;
    }

    public void setOrdenPadre(Short ordenPadre) {
        this.ordenPadre = ordenPadre;
    }

    public List<PermiteUrlFunciones> getPermiteUrlFuncionesList() {
        return permiteUrlFuncionesList;
    }

    public void setPermiteUrlFuncionesList(List<PermiteUrlFunciones> permiteUrlFuncionesList) {
        this.permiteUrlFuncionesList = permiteUrlFuncionesList;
    }
    
    

}
