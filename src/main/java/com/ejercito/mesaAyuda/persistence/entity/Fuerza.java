/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.ejercito.mesaAyuda.persistence.entity;

import java.io.Serializable;
import javax.persistence.Basic;
import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;

/**
 *
 * @author nelson.rueda
 */
@Entity
@Table(name = "FUERZA")

public class Fuerza implements Serializable {

    private static final long serialVersionUID = 1L;
    // @Max(value=?)  @Min(value=?)//if you know range of your decimal fields consider using these annotations to enforce field validation
    @Id
    @Basic(optional = false)
    @Column(name = "ID_FUERZA")
    private Integer idFuerza;
    @Column(name = "ABREVIATURA")
    private String abreviatura;
    @Column(name = "NOMBRE")
    private String nombre;
//    @OneToMany(mappedBy = "idFuerzaSiath")
//    private List<Empleado> empleadoList;

    public Fuerza() {
    }

    public Fuerza(Integer idFuerza, String abreviatura, String nombre) {
        this.idFuerza = idFuerza;
        this.abreviatura = abreviatura;
        this.nombre = nombre;
    }
    
    

    public Fuerza(Integer idFuerza) {
        this.idFuerza = idFuerza;
    }

    public Integer getIdFuerza() {
        return idFuerza;
    }

    public void setIdFuerza(Integer idFuerza) {
        this.idFuerza = idFuerza;
    }

    public String getAbreviatura() {
        return abreviatura;
    }

    public void setAbreviatura(String abreviatura) {
        this.abreviatura = abreviatura;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

//    @XmlTransient
//    public List<Empleado> getEmpleadoList() {
//        return empleadoList;
//    }
//
//    public void setEmpleadoList(List<Empleado> empleadoList) {
//        this.empleadoList = empleadoList;
//    }

    @Override
    public int hashCode() {
        int hash = 0;
        hash += (idFuerza != null ? idFuerza.hashCode() : 0);
        return hash;
    }

    @Override
    public boolean equals(Object object) {
        // TODO: Warning - this method won't work in the case the id fields are not set
        if (!(object instanceof Fuerza)) {
            return false;
        }
        Fuerza other = (Fuerza) object;
        if ((this.idFuerza == null && other.idFuerza != null) || (this.idFuerza != null && !this.idFuerza.equals(other.idFuerza))) {
            return false;
        }
        return true;
    }

    @Override
    public String toString() {
        return "co.mil.ejercito.getde.mesa.entidades.Fuerza[ idFuerza=" + idFuerza + " ]";
    }
    
}
