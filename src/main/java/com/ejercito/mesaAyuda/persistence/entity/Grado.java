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
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.NamedQueries;
import javax.persistence.NamedQuery;
import javax.persistence.OneToMany;
import javax.persistence.Table;
import javax.xml.bind.annotation.XmlRootElement;
import javax.xml.bind.annotation.XmlTransient;

/**
 *
 * @author nelson.rueda
 */
@Entity
@Table(name = "GRADO")
public class Grado implements Serializable {

    @Column(name = "FUERZA_SIATH")
    private Integer fuerzaSiath;

    private static final long serialVersionUID = 1L;
    @Id
    @Basic(optional = false)
    @Column(name = "ID")
    private Long id;
    @Column(name = "NOMBRE")
    private String nombre;
    @Column(name = "DESCRIPCION")
    private String descripcion;
    @Column(name = "ID_SIATH")
    private String idSiath;
    @Column(name = "CATEGORIA")
    private String categoria;
    @Column(name = "ID_CATEGORIA_SIATH")
    private Long idCategoriaSiath;
    @Column(name = "ORDEN")
    private Long orden;
    
    @Column(name = "PERIODICIDAD_CONCEPTOS")
    private BigInteger periodicidadConceptos;
    @OneToMany(mappedBy = "gradoFk")
    private List<Empleado> empleadoList;

    public Grado() {
    }

    public Grado(Long id) {
        this.id = id;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getDescripcion() {
        return descripcion;
    }

    public void setDescripcion(String descripcion) {
        this.descripcion = descripcion;
    }

    public String getIdSiath() {
        return idSiath;
    }

    public void setIdSiath(String idSiath) {
        this.idSiath = idSiath;
    }

    

    public String getCategoria() {
        return categoria;
    }

    public void setCategoria(String categoria) {
        this.categoria = categoria;
    }

    public Long getIdCategoriaSiath() {
        return idCategoriaSiath;
    }

    public void setIdCategoriaSiath(Long idCategoriaSiath) {
        this.idCategoriaSiath = idCategoriaSiath;
    }

    public Long getOrden() {
        return orden;
    }

    public void setOrden(Long orden) {
        this.orden = orden;
    }

    public BigInteger getPeriodicidadConceptos() {
        return periodicidadConceptos;
    }

    public void setPeriodicidadConceptos(BigInteger periodicidadConceptos) {
        this.periodicidadConceptos = periodicidadConceptos;
    }

    @XmlTransient
    public List<Empleado> getEmpleadoList() {
        return empleadoList;
    }

    public void setEmpleadoList(List<Empleado> empleadoList) {
        this.empleadoList = empleadoList;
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
        if (!(object instanceof Grado)) {
            return false;
        }
        Grado other = (Grado) object;
        if ((this.id == null && other.id != null) || (this.id != null && !this.id.equals(other.id))) {
            return false;
        }
        return true;
    }

    @Override
    public String toString() {
        return "co.mil.ejercito.getde.mesa.entidades.Grado[ id=" + id + " ]";
    }

    public Integer getFuerzaSiath() {
        return fuerzaSiath;
    }

    public void setFuerzaSiath(Integer fuerzaSiath) {
        this.fuerzaSiath = fuerzaSiath;
    }

   

    
    
}
