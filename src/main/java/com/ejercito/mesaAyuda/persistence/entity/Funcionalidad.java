/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.ejercito.mesaAyuda.persistence.entity;


import lombok.Data;

import java.io.Serializable;
import java.util.List;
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

/**
 *
 * @author nelson.rueda
 */
@Data
@Entity
@Table(name = "FUNCIONALIDAD")

public class Funcionalidad implements Serializable {

    private static final long serialVersionUID = 1L;
    @Id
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
    @OneToMany(cascade = CascadeType.ALL, mappedBy = "funcionalidadFk")
    private List<PermiteUrlFunciones> permiteUrlFuncionesList;
    @OneToMany(cascade = CascadeType.ALL, mappedBy = "funcionalidadFk")
    private List<FuncionalidadXRol> funcionalidadXRolList;
    @OneToMany(cascade = CascadeType.ALL, mappedBy = "funcionalidadPadreFk")
    private List<Funcionalidad> funcionalidadList;
    @JoinColumn(name = "FUNCIONALIDAD_PADRE_FK", referencedColumnName = "ID")
    @ManyToOne
    private Funcionalidad funcionalidadPadreFk;

    @Transient
    public String getDescripcionActivo() {
        return (this.estado.equals("1")) ? "SI" : "NO";

    }

}
