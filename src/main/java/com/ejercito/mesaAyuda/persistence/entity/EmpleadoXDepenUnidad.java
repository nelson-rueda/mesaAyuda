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
import javax.persistence.NamedQueries;
import javax.persistence.NamedQuery;
import javax.persistence.SequenceGenerator;
import javax.persistence.Table;
import javax.persistence.Temporal;
import javax.persistence.TemporalType;
import javax.xml.bind.annotation.XmlRootElement;

/**
 *
 * @author nelson.rueda
 */
@Entity
@Table(name = "EMPLEADO_X_DEPEN_UNIDAD")
@XmlRootElement
@NamedQueries({
    @NamedQuery(name = "EmpleadoXDepenUnidad.findAll", query = "SELECT e FROM EmpleadoXDepenUnidad e")
    , @NamedQuery(name = "EmpleadoXDepenUnidad.findById", query = "SELECT e FROM EmpleadoXDepenUnidad e WHERE e.id = :id")})
public class EmpleadoXDepenUnidad implements Serializable {

    private static final long serialVersionUID = 1L;
    //  @Max(value=?)  @Min(value=?)//if you know range of your decimal fields consider using these annotations to enforce field validation
    @Id
    @Basic(optional = false)
    @GeneratedValue(generator = "SEC_EMPLEADO_X_DEP_UNIDAD", strategy = GenerationType.SEQUENCE)
    @SequenceGenerator(name = "SEC_EMPLEADO_X_DEP_UNIDAD", sequenceName = "SEC_EMPLEADO_X_DEP_UNIDAD", allocationSize = 1)
    @Column(name = "ID")
    private BigDecimal id;

    @JoinColumn(name = "AREA_DEP_X_UNI_FK", referencedColumnName = "ID")
    @ManyToOne(optional = false)
    private AreaDepenXUnidad areadepenXUnidadFk;
    
    @JoinColumn(name = "EMPLEADO_FK", referencedColumnName = "ID")
    @ManyToOne(optional = false)
    private Empleado empleadoFk;

    @Column(name = "FECHA_CREA")
    @Temporal(TemporalType.TIMESTAMP)
    private Date fechaCrea;
    
    @Column(name = "QUIEN_CREA")
    private String quienCrea;
    
    @Column(name = "FECHA_MODIFICA")
    @Temporal(TemporalType.TIMESTAMP)
    private Date fechaModifica;
    
    @Column(name = "QUIEN_MODIFICA")
    private String quienModifica;
  
    
    public EmpleadoXDepenUnidad() {
    }

    public EmpleadoXDepenUnidad(BigDecimal id) {
        this.id = id;
    }

    public BigDecimal getId() {
        return id;
    }

    public void setId(BigDecimal id) {
        this.id = id;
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
        if (!(object instanceof EmpleadoXDepenUnidad)) {
            return false;
        }
        EmpleadoXDepenUnidad other = (EmpleadoXDepenUnidad) object;
        if ((this.id == null && other.id != null) || (this.id != null && !this.id.equals(other.id))) {
            return false;
        }
        return true;
    }

    @Override
    public String toString() {
        return "co.mil.ejercito.getde.mesa.entidades.EmpleadoXDepenUnidad[ id=" + id + " ]";
    }

    public AreaDepenXUnidad getAreadepenXUnidadFk() {
        return areadepenXUnidadFk;
    }

    public void setAreadepenXUnidadFk(AreaDepenXUnidad areadepenXUnidadFk) {
        this.areadepenXUnidadFk = areadepenXUnidadFk;
    }

    public Empleado getEmpleadoFk() {
        return empleadoFk;
    }

    public void setEmpleadoFk(Empleado empleadoFk) {
        this.empleadoFk = empleadoFk;
    }

    public Date getFechaCrea() {
        return fechaCrea;
    }

    public void setFechaCrea(Date fechaCrea) {
        this.fechaCrea = fechaCrea;
    }

    public String getQuienCrea() {
        return quienCrea;
    }

    public void setQuienCrea(String quienCrea) {
        this.quienCrea = quienCrea;
    }

    public Date getFechaModifica() {
        return fechaModifica;
    }

    public void setFechaModifica(Date fechaModifica) {
        this.fechaModifica = fechaModifica;
    }

    public String getQuienModifica() {
        return quienModifica;
    }

    public void setQuienModifica(String quienModifica) {
        this.quienModifica = quienModifica;
    }
    
    
    
    
    

}
