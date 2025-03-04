/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.ejercito.mesaAyuda.persistence.entity;

import java.io.Serializable;
import java.math.BigDecimal;
import java.util.Date;
import java.util.List;
import javax.persistence.Basic;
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
import javax.persistence.Temporal;
import javax.persistence.TemporalType;
import javax.xml.bind.annotation.XmlTransient;

/**
 *
 * @author nelson.rueda
 */
@Entity
@Table(name = "MSJ_TICKET")

public class MsjTicket implements Serializable {

    private static final long serialVersionUID = 1L;
    // @Max(value=?)  @Min(value=?)//if you know range of your decimal fields consider using these annotations to enforce field validation
    @Id
    @Basic(optional = false)
    @GeneratedValue(generator = "SEC_MSJ_TICKET", strategy = GenerationType.SEQUENCE)
    @SequenceGenerator(name = "SEC_MSJ_TICKET", sequenceName = "SEC_MSJ_TICKET", allocationSize = 1)
    @Column(name = "ID")
    private BigDecimal id;
 
    @Column(name = "DETALLE_MENSAJE")
    private String detalleMensaje;
    
    @Column(name = "FECHA_ENVIO")
    @Temporal(TemporalType.TIMESTAMP)
    private Date fechaEnvio;
   
    @Column(name = "TIPO_MENSAJE")
    private String tipoMensaje;
    @JoinColumn(name = "EMPLEADO_ENVIA_FK", referencedColumnName = "ID")
    @ManyToOne
    private Empleado empleadoEnviaFk;
    @JoinColumn(name = "TICKET_FK", referencedColumnName = "ID")
    @ManyToOne(optional = false)
    private Ticket ticketFk;
    @OneToMany(cascade = CascadeType.ALL, mappedBy = "msjTicketFk")
    private List<ArchivoTicket> archivoTicketList;

    public MsjTicket() {
    }

    public MsjTicket(BigDecimal id) {
        this.id = id;
    }

    public BigDecimal getId() {
        return id;
    }

    public void setId(BigDecimal id) {
        this.id = id;
    }

    public String getDetalleMensaje() {
        return detalleMensaje;
    }

    public void setDetalleMensaje(String detalleMensaje) {
        this.detalleMensaje = detalleMensaje;
    }

    public Date getFechaEnvio() {
        return fechaEnvio;
    }

    public void setFechaEnvio(Date fechaEnvio) {
        this.fechaEnvio = fechaEnvio;
    }

    public String getTipoMensaje() {
        return tipoMensaje;
    }

    public void setTipoMensaje(String tipoMensaje) {
        this.tipoMensaje = tipoMensaje;
    }

    public Empleado getEmpleadoEnviaFk() {
        return empleadoEnviaFk;
    }

    public void setEmpleadoEnviaFk(Empleado empleadoEnviaFk) {
        this.empleadoEnviaFk = empleadoEnviaFk;
    }

    public Ticket getTicketFk() {
        return ticketFk;
    }

    public void setTicketFk(Ticket ticketFk) {
        this.ticketFk = ticketFk;
    }

    @XmlTransient
    public List<ArchivoTicket> getArchivoTicketList() {
        return archivoTicketList;
    }

    public void setArchivoTicketList(List<ArchivoTicket> archivoTicketList) {
        this.archivoTicketList = archivoTicketList;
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
        if (!(object instanceof MsjTicket)) {
            return false;
        }
        MsjTicket other = (MsjTicket) object;
        if ((this.id == null && other.id != null) || (this.id != null && !this.id.equals(other.id))) {
            return false;
        }
        return true;
    }

    @Override
    public String toString() {
        return "co.mil.ejercito.getde.mesa.entidades.MsjTicket[ id=" + id + " ]";
    }
    
}
