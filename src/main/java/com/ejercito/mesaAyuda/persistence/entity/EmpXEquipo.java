/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.ejercito.mesaAyuda.persistence.entity;

import lombok.Data;

import java.io.Serializable;
import java.math.BigDecimal;
import java.util.Date;
import javax.persistence.Basic;
import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.JoinColumn;
import javax.persistence.ManyToOne;
import javax.persistence.SequenceGenerator;
import javax.persistence.Table;
import javax.persistence.Temporal;
import javax.persistence.TemporalType;

/**
 *
 * @author nelson.rueda
 */
@Data
@Entity
@Table(name = "EMP_X_EQUIPO")

public class EmpXEquipo implements Serializable {

    private static final long serialVersionUID = 1L;
    @Id
    @GeneratedValue(generator = "SEC_EMPLEADOXEQUIPO", strategy = GenerationType.SEQUENCE)
    @SequenceGenerator(name = "SEC_EMPLEADOXEQUIPO", sequenceName = "SEC_EMPLEADOXEQUIPO", allocationSize = 1)
    @Column(name = "ID")
    private BigDecimal id;
    @Column(name = "FECHA_ASIGNA")
    private Date fechaAsigna;
    @Column(name = "FECHA_ACTUALIZA")
    private Date fechaActualiza;
    @Column(name = "IP_ASIGNA")
    private String ipAsigna;
    @Column(name = "IP_ACTUALIZA")
    private String ipActualiza;
    @Column(name = "QUIEN_ASIGNA")
    private String quienAsigna;
    @Column(name = "QUIEN_ACTUALIZA")
    private String quienActualiza;
    @JoinColumn(name = "EMPLEADO_FK", referencedColumnName = "ID")
    @ManyToOne
    private Empleado empleadoFk;
    @JoinColumn(name = "EQUIPO_SOP_FK", referencedColumnName = "ID")
    @ManyToOne
    private EquipoSop equipoSopFk;

}
