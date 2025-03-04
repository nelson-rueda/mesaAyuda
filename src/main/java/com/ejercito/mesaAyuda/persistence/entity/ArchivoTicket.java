/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.ejercito.mesaAyuda.persistence.entity;

import java.io.Serializable;
import java.math.BigDecimal;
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

/**
 *
 * @author nelson.rueda
 */
@Entity
@Table(name = "ARCHIVO_TICKET")

public class ArchivoTicket implements Serializable {

    private static final long serialVersionUID = 1L;
    // @Max(value=?)  @Min(value=?)//if you know range of your decimal fields consider using these annotations to enforce field validation
    @Id
    @Basic(optional = false)
    @GeneratedValue(generator = "SEC_ARCHIVO_TICKET", strategy = GenerationType.SEQUENCE)
    @SequenceGenerator(name = "SEC_ARCHIVO_TICKET", sequenceName = "SEC_ARCHIVO_TICKET", allocationSize = 1)

    @Column(name = "ID")
    private BigDecimal id;

    @Column(name = "NOMBRE_ARCHIVO")
    private String nombreArchivo;

    @Column(name = "TIPO_ARCHIVO")
    private String tipoArchivo;

    @Column(name = "RUTA_ARCHIVO")
    private String rutaArchivo;
    @JoinColumn(name = "MSJ_TICKET_FK", referencedColumnName = "ID")
    @ManyToOne(optional = false)
    private MsjTicket msjTicketFk;

    public ArchivoTicket() {
    }

    public ArchivoTicket(BigDecimal id) {
        this.id = id;
    }

    public BigDecimal getId() {
        return id;
    }

    public void setId(BigDecimal id) {
        this.id = id;
    }

    public String getNombreArchivo() {
        return nombreArchivo;
    }

    public void setNombreArchivo(String nombreArchivo) {
        this.nombreArchivo = nombreArchivo;
    }

    public String getTipoArchivo() {
        return tipoArchivo;
    }

    public void setTipoArchivo(String tipoArchivo) {
        this.tipoArchivo = tipoArchivo;
    }

    public String getRutaArchivo() {
        return rutaArchivo;
    }

    public void setRutaArchivo(String rutaArchivo) {
        this.rutaArchivo = rutaArchivo;
    }

    public MsjTicket getMsjTicketFk() {
        return msjTicketFk;
    }

    public void setMsjTicketFk(MsjTicket msjTicketFk) {
        this.msjTicketFk = msjTicketFk;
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
        if (!(object instanceof ArchivoTicket)) {
            return false;
        }
        ArchivoTicket other = (ArchivoTicket) object;
        if ((this.id == null && other.id != null) || (this.id != null && !this.id.equals(other.id))) {
            return false;
        }
        return true;
    }

    @Override
    public String toString() {
        return "co.mil.ejercito.getde.mesa.entidades.ArchivoTicket[ id=" + id + " ]";
    }
    
}
