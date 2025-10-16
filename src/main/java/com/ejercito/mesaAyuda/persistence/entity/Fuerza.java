/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.ejercito.mesaAyuda.persistence.entity;

import lombok.Data;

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
@Data
@Entity
@Table(name = "FUERZA")

public class Fuerza implements Serializable {

    private static final long serialVersionUID = 1L;
    @Id
    @Column(name = "ID_FUERZA")
    private Integer idFuerza;
    @Column(name = "ABREVIATURA")
    private String abreviatura;
    @Column(name = "NOMBRE")
    private String nombre;

    public Fuerza() {
    }

    public Fuerza(Integer idFuerza, String abreviatura, String nombre) {
        this.idFuerza = idFuerza;
        this.abreviatura = abreviatura;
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
}
