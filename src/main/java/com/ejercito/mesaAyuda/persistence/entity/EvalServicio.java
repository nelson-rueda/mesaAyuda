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
import javax.persistence.SequenceGenerator;
import javax.persistence.Table;
import javax.persistence.Temporal;
import javax.persistence.TemporalType;
/**
 *
 * @author nelson.rueda
 */
@Entity
@Table(name = "EVAL_SERVICIO")

public class EvalServicio implements Serializable {

    private static final long serialVersionUID = 1L;
    // @Max(value=?)  @Min(value=?)//if you know range of your decimal fields consider using these annotations to enforce field validation
    @Id
    @Basic(optional = false)
    @GeneratedValue(generator = "SEC_EVAL_SERVICIO", strategy = GenerationType.SEQUENCE)
    @SequenceGenerator(name = "SEC_EVAL_SERVICIO", sequenceName = "SEC_EVAL_SERVICIO", allocationSize = 1)
    @Column(name = "ID")
    private BigDecimal id;
    @Column(name = "ACEPTA_ACTIVIDADES")
    private String aceptaActividades;
    @Column(name = "OBSERVACIONES")
    private String observaciones;
    @Column(name = "FECHA_EVALUACION")
    @Temporal(TemporalType.TIMESTAMP)
    private Date fechaEvaluacion;
    @Column(name = "ACTITUD_TECNICO")
    private Short actitudTecnico;
    @Column(name = "TIEMPO_ATEN_SOLU")
    private Short tiempoAtenSolu;
    @Column(name = "INFORMACION_AVANCE")
    private Short informacionAvance;
    @Column(name = "EVALUACION_TOTAL")
    private Short evaluacionTotal;
    @Column(name = "EVALUACION_APP")
    private Short evaluacionApp;
    @Column(name = "OBSERVACION_APP")
    private String observacionApp;
    

    public EvalServicio() {
    }

    public EvalServicio(BigDecimal id) {
        this.id = id;
    }

    public BigDecimal getId() {
        return id;
    }

    public void setId(BigDecimal id) {
        this.id = id;
    }

    public String getAceptaActividades() {
        return aceptaActividades;
    }

    public void setAceptaActividades(String aceptaActividades) {
        this.aceptaActividades = aceptaActividades;
    }

    public String getObservaciones() {
        return observaciones;
    }

    public void setObservaciones(String observaciones) {
        this.observaciones = observaciones;
    }

    public Date getFechaEvaluacion() {
        return fechaEvaluacion;
    }

    public void setFechaEvaluacion(Date fechaEvaluacion) {
        this.fechaEvaluacion = fechaEvaluacion;
    }

    public Short getActitudTecnico() {
        return actitudTecnico;
    }

    public void setActitudTecnico(Short actitudTecnico) {
        this.actitudTecnico = actitudTecnico;
    }

    public Short getTiempoAtenSolu() {
        return tiempoAtenSolu;
    }

    public void setTiempoAtenSolu(Short tiempoAtenSolu) {
        this.tiempoAtenSolu = tiempoAtenSolu;
    }

    public Short getInformacionAvance() {
        return informacionAvance;
    }

    public void setInformacionAvance(Short informacionAvance) {
        this.informacionAvance = informacionAvance;
    }

    public Short getEvaluacionTotal() {
        return evaluacionTotal;
    }

    public void setEvaluacionTotal(Short evaluacionTotal) {
        this.evaluacionTotal = evaluacionTotal;
    }

    public Short getEvaluacionApp() {
        return evaluacionApp;
    }

    public void setEvaluacionApp(Short evaluacionApp) {
        this.evaluacionApp = evaluacionApp;
    }

    public String getObservacionApp() {
        return observacionApp;
    }

    public void setObservacionApp(String observacionApp) {
        this.observacionApp = observacionApp;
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
        if (!(object instanceof EvalServicio)) {
            return false;
        }
        EvalServicio other = (EvalServicio) object;
        if ((this.id == null && other.id != null) || (this.id != null && !this.id.equals(other.id))) {
            return false;
        }
        return true;
    }

    @Override
    public String toString() {
        return "co.mil.ejercito.getde.mesa.entidades.EvalServicio[ id=" + id + " ]";
    }
    
}
