/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.ejercito.mesaAyuda.persistence.entity;

import java.io.Serializable;
import java.math.BigDecimal;
import java.math.BigInteger;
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
@Table(name = "HISTORICO_ADMIN_UNIDAD")

public class HistoricoAdminUnidad implements Serializable {

    private static final long serialVersionUID = 1L;
    // @Max(value=?)  @Min(value=?)//if you know range of your decimal fields consider using these annotations to enforce field validation
    @Id
    @Basic(optional = false)
    @GeneratedValue(generator = "SEC_HISTORICO_ADMIN_UNIDAD", strategy = GenerationType.SEQUENCE)
    @SequenceGenerator(name = "SEC_HISTORICO_ADMIN_UNIDAD", sequenceName = "SEC_HISTORICO_ADMIN_UNIDAD", allocationSize = 1)
    @Column(name = "ID")
    private BigDecimal id;
    @Column(name = "ID_UNIDAD")
    private BigInteger idUnidad;
   
    @Column(name = "SIGLA_UNIDAD")
    private String siglaUnidad;
    
    @Column(name = "USUARIO_QUITA")
    private String usuarioQuita;
    
    @Column(name = "USUARIO_ASIGNA")
    private String usuarioAsigna;
    
    @Column(name = "NOMBRES_ADMIN")
    private String nombresAdmin;
   
    @Column(name = "CEDULA")
    private String cedula;
    
    @Column(name = "FECHA_DESDE")
    @Temporal(TemporalType.TIMESTAMP)
    private Date fechaDesde;
    
    @Column(name = "FECHA_HASTA")
    @Temporal(TemporalType.TIMESTAMP)
    private Date fechaHasta;

    public HistoricoAdminUnidad() {
    }

    public HistoricoAdminUnidad(BigDecimal id) {
        this.id = id;
    }

    public BigDecimal getId() {
        return id;
    }

    public void setId(BigDecimal id) {
        this.id = id;
    }

    public BigInteger getIdUnidad() {
        return idUnidad;
    }

    public void setIdUnidad(BigInteger idUnidad) {
        this.idUnidad = idUnidad;
    }

    public String getSiglaUnidad() {
        return siglaUnidad;
    }

    public void setSiglaUnidad(String siglaUnidad) {
        this.siglaUnidad = siglaUnidad;
    }

    public String getNombresAdmin() {
        return nombresAdmin;
    }

    public void setNombresAdmin(String nombresAdmin) {
        this.nombresAdmin = nombresAdmin;
    }

    public String getCedula() {
        return cedula;
    }

    public void setCedula(String cedula) {
        this.cedula = cedula;
    }

    public Date getFechaDesde() {
        return fechaDesde;
    }

    public void setFechaDesde(Date fechaDesde) {
        this.fechaDesde = fechaDesde;
    }

    public Date getFechaHasta() {
        return fechaHasta;
    }

    public void setFechaHasta(Date fechaHasta) {
        this.fechaHasta = fechaHasta;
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
        if (!(object instanceof HistoricoAdminUnidad)) {
            return false;
        }
        HistoricoAdminUnidad other = (HistoricoAdminUnidad) object;
        if ((this.id == null && other.id != null) || (this.id != null && !this.id.equals(other.id))) {
            return false;
        }
        return true;
    }

    @Override
    public String toString() {
        return "co.mil.ejercito.getde.mesa.entidades.HistoricoAdminUnidad[ id=" + id + " ]";
    }

    public String getUsuarioQuita() {
        return usuarioQuita;
    }

    public void setUsuarioQuita(String usuarioQuita) {
        this.usuarioQuita = usuarioQuita;
    }

    public String getUsuarioAsigna() {
        return usuarioAsigna;
    }

    public void setUsuarioAsigna(String usuarioAsigna) {
        this.usuarioAsigna = usuarioAsigna;
    }
    
}
