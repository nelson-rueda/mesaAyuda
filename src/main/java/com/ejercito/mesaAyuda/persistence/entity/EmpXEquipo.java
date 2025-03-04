/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.ejercito.mesaAyuda.persistence.entity;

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
@Entity
@Table(name = "EMP_X_EQUIPO")

public class EmpXEquipo implements Serializable {

    private static final long serialVersionUID = 1L;
    // @Max(value=?)  @Min(value=?)//if you know range of your decimal fields consider using these annotations to enforce field validation
    @Id
    @Basic(optional = false)
    @GeneratedValue(generator = "SEC_EMPLEADOXEQUIPO", strategy = GenerationType.SEQUENCE)
    @SequenceGenerator(name = "SEC_EMPLEADOXEQUIPO", sequenceName = "SEC_EMPLEADOXEQUIPO", allocationSize = 1)
    @Column(name = "ID")
    private BigDecimal id;
    @Column(name = "FECHA_ASIGNA")
    @Temporal(TemporalType.TIMESTAMP)
    private Date fechaAsigna;
    @Column(name = "FECHA_ACTUALIZA")
    @Temporal(TemporalType.TIMESTAMP)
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
    @ManyToOne(optional = false)
    private Empleado empleadoFk;
    @JoinColumn(name = "EQUIPO_SOP_FK", referencedColumnName = "ID")
    @ManyToOne(optional = false)
    private EquipoSop equipoSopFk;

    public EmpXEquipo() {
    }

    public EmpXEquipo(BigDecimal id) {
        this.id = id;
    }

    public BigDecimal getId() {
        return id;
    }

    public void setId(BigDecimal id) {
        this.id = id;
    }

    public Date getFechaAsigna() {
        return fechaAsigna;
    }

    public void setFechaAsigna(Date fechaAsigna) {
        this.fechaAsigna = fechaAsigna;
    }

    public Date getFechaActualiza() {
        return fechaActualiza;
    }

    public void setFechaActualiza(Date fechaActualiza) {
        this.fechaActualiza = fechaActualiza;
    }

    public String getIpAsigna() {
        return ipAsigna;
    }

    public void setIpAsigna(String ipAsigna) {
        this.ipAsigna = ipAsigna;
    }

    public String getIpActualiza() {
        return ipActualiza;
    }

    public void setIpActualiza(String ipActualiza) {
        this.ipActualiza = ipActualiza;
    }

    public String getQuienAsigna() {
        return quienAsigna;
    }

    public void setQuienAsigna(String quienAsigna) {
        this.quienAsigna = quienAsigna;
    }

    public String getQuienActualiza() {
        return quienActualiza;
    }

    public void setQuienActualiza(String quienActualiza) {
        this.quienActualiza = quienActualiza;
    }

    public Empleado getEmpleadoFk() {
        return empleadoFk;
    }

    public void setEmpleadoFk(Empleado empleadoFk) {
        this.empleadoFk = empleadoFk;
    }

    public EquipoSop getEquipoSopFk() {
        return equipoSopFk;
    }

    public void setEquipoSopFk(EquipoSop equipoSopFk) {
        this.equipoSopFk = equipoSopFk;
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
        if (!(object instanceof EmpXEquipo)) {
            return false;
        }
        EmpXEquipo other = (EmpXEquipo) object;
        if ((this.id == null && other.id != null) || (this.id != null && !this.id.equals(other.id))) {
            return false;
        }
        return true;
    }

    @Override
    public String toString() {
        return "co.mil.ejercito.getde.mesa.entidades.EmpXEquipo[ id=" + id + " ]";
    }
    
}
