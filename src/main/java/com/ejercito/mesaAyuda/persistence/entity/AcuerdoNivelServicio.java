/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.ejercito.mesaAyuda.persistence.entity;

import java.io.Serializable;
import java.util.Date;
import java.util.List;
import javax.persistence.Basic;
import javax.persistence.CascadeType;
import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.OneToMany;
import javax.persistence.SequenceGenerator;
import javax.persistence.Table;
import javax.persistence.Temporal;
import javax.persistence.TemporalType;
import javax.persistence.Transient;
import javax.xml.bind.annotation.XmlTransient;

/**
 *
 * @author ciro.mora
 */
@Entity
@Table(name = "ACUERDO_N_S")
public class AcuerdoNivelServicio implements Serializable {

    private static final long serialVersionUID = 1L;
    // @Max(value=?)  @Min(value=?)//if you know range of your decimal fields consider using these annotations to enforce field validation
    @Id
    @Basic(optional = false)
    @GeneratedValue(generator = "SEC_ANS", strategy = GenerationType.SEQUENCE)
    @SequenceGenerator(name = "SEC_ANS", sequenceName = "SEC_ANS", allocationSize = 1)

    @Column(name = "ID")
    private Integer id;

    @Column(name = "NOMBRE")
    private String nombre;
 
    @Column(name = "DESCRIPCION")
    private String descripcion;
  
    @Column(name = "IP_CREA")
    private String ipCrea;

    @Column(name = "IP_ACTUALIZA")
    private String ipActualiza;
  
    @Column(name = "QUIEN_CREA")
    private String quienCrea;

    @Column(name = "QUIEN_ACTUALIZA")
    private String quienActualiza;
    
    @Column(name = "FECHA_ACTUALIZA")
    @Temporal(TemporalType.TIMESTAMP)
    private Date fechaActualiza;
    
    @Column(name = "FECHA_CREA")
    @Temporal(TemporalType.TIMESTAMP)
    private Date fechaCrea;

    @Column(name = "HORAS_ANS")
    private int horasAns;
    
    @Column(name = "ACTIVO")
    private boolean activo;
    
    @Column(name = "NIVEL_PRIORIDAD")
    private Integer nivelPrioridad;
    
    @OneToMany(cascade = CascadeType.ALL, mappedBy = "acuerdoNSFk")
    private List<Ticket> ticketList;
    
    @OneToMany(cascade = CascadeType.ALL, mappedBy = "ansFk")
    private List<TemaSoporte> temaSoporteList;

    public AcuerdoNivelServicio() {
    }

    public AcuerdoNivelServicio(Integer id) {
        this.id = id;
    }

    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getDescripcion() {
        return descripcion;
    }

    public void setDescripcion(String descripcion) {
        this.descripcion = descripcion;
    }

    public String getIpCrea() {
        return ipCrea;
    }

    public void setIpCrea(String ipCrea) {
        this.ipCrea = ipCrea;
    }

    public String getIpActualiza() {
        return ipActualiza;
    }

    public void setIpActualiza(String ipActualiza) {
        this.ipActualiza = ipActualiza;
    }

    public String getQuienCrea() {
        return quienCrea;
    }

    public void setQuienCrea(String quienCrea) {
        this.quienCrea = quienCrea;
    }

    public String getQuienActualiza() {
        return quienActualiza;
    }

    public void setQuienActualiza(String quienActualiza) {
        this.quienActualiza = quienActualiza;
    }

    public Date getFechaActualiza() {
        return fechaActualiza;
    }

    public void setFechaActualiza(Date fechaActualiza) {
        this.fechaActualiza = fechaActualiza;
    }

    public Date getFechaCrea() {
        return fechaCrea;
    }

    public void setFechaCrea(Date fechaCrea) {
        this.fechaCrea = fechaCrea;
    }

    public int getHorasAns() {
        return horasAns;
    }

    public void setHorasAns(int horasAns) {
        this.horasAns = horasAns;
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
        if (!(object instanceof AcuerdoNivelServicio)) {
            return false;
        }
        AcuerdoNivelServicio other = (AcuerdoNivelServicio) object;
        if ((this.id == null && other.id != null) || (this.id != null && !this.id.equals(other.id))) {
            return false;
        }
        return true;
    }

    @Override
    public String toString() {
        return "co.mil.ejercito.getde.mesa.entidades.AcuerdoNivelServicio[ id=" + id + " ]";
    }

    @Transient
    public String getEstadoAns() {
        return (this.activo) ? "SI" : "NO";
    }

    @Transient
    public String getDescripcionNivelPrioridad() {
        switch (nivelPrioridad) {
            case 1:
                return "MUY URGENTE";
            case 2:
                return "URGENTE";
            case 3:
                return "NORMAL";
            case 4:
                return "MEDIA";    
            case 5:
                return "BAJA";
            case 6:
                return "MUY BAJA";
            default:
                return "NORMAL";

        }

    }

    public int getNivelPrioridad() {
        return nivelPrioridad;
    }

    public void setNivelPrioridad(int nivelPrioridad) {
        this.nivelPrioridad = nivelPrioridad;
    }

    @XmlTransient
    public List<Ticket> getTicketList() {
        return ticketList;
    }

    public void setTicketList(List<Ticket> ticketList) {
        this.ticketList = ticketList;
    }

    @XmlTransient
    public List<TemaSoporte> getTemaSoporteList() {
        return temaSoporteList;
    }

    public void setTemaSoporteList(List<TemaSoporte> temaSoporteList) {
        this.temaSoporteList = temaSoporteList;
    }

    public boolean isActivo() {
        return activo;
    }

    public void setActivo(boolean activo) {
        this.activo = activo;
    }

}
