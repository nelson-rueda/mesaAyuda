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
import javax.persistence.Transient;

/**
 *
 * @author nelson.rueda
 */
@Entity
@Table(name = "TEMAS")
public class Tema implements Serializable {

    private static final long serialVersionUID = 1L;
    // @Max(value=?)  @Min(value=?)//if you know range of your decimal fields consider using these annotations to enforce field validation
    @Id
    @Basic(optional = false)
    @GeneratedValue(generator = "SEC_TEMA", strategy = GenerationType.SEQUENCE)
    @SequenceGenerator(name = "SEC_TEMA", sequenceName = "SEC_TEMA", allocationSize = 1)
    @Column(name = "ID")
    private BigDecimal id;
    @Basic(optional = false)
    @Column(name = "NOMBRE")
    private String nombre;

    @Column(name = "IP_CREA")
    private String ipCrea;
    @Column(name = "ACTIVO")
    private boolean activo;

    @Column(name = "QUIEN_CREA")
    private String quienCrea;

    @Column(name = "IP_ACTUALIZA")
    private String ipActualiza;

    @Column(name = "QUIEN_ACTUALIZA")
    private String quienActualiza;
    @Column(name = "FECHA_CREA")
    @Temporal(TemporalType.TIMESTAMP)
    private Date fechaCrea;

    @Column(name = "DESCRIPCION")
    private String descripcion;

    @Column(name = "FECHA_ACTUALIZA")
    @Temporal(TemporalType.TIMESTAMP)
    private Date fechaActualiza;

    @JoinColumn(name = "AREA_DEP_FK", referencedColumnName = "ID")
    @ManyToOne(optional = false)
    private AreaDepen areaDepFk;
    @OneToMany(mappedBy = "temaFk")
    private List<TemaSoporte> temaSoporteList;

    @OneToMany(mappedBy = "temaFk")
    private List<SubTema> SubTemaList;

    public Tema() {
    }

    public Tema(BigDecimal id) {
        this.id = id;
    }

    public Tema(BigDecimal id, String nombre) {
        this.id = id;
        this.nombre = nombre;
    }

    public BigDecimal getId() {
        return id;
    }

    public void setId(BigDecimal id) {
        this.id = id;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getIpCrea() {
        return ipCrea;
    }

    public void setIpCrea(String ipCrea) {
        this.ipCrea = ipCrea;
    }

    public String getQuienCrea() {
        return quienCrea;
    }

    public void setQuienCrea(String quienCrea) {
        this.quienCrea = quienCrea;
    }

    public String getIpActualiza() {
        return ipActualiza;
    }

    public void setIpActualiza(String ipActualiza) {
        this.ipActualiza = ipActualiza;
    }

    public String getQuienActualiza() {
        return quienActualiza;
    }

    public void setQuienActualiza(String quienActualiza) {
        this.quienActualiza = quienActualiza;
    }

    public Date getFechaCrea() {
        return fechaCrea;
    }

    public void setFechaCrea(Date fechaCrea) {
        this.fechaCrea = fechaCrea;
    }

    public Date getFechaActualiza() {
        return fechaActualiza;
    }

    public void setFechaActualiza(Date fechaActualiza) {
        this.fechaActualiza = fechaActualiza;
    }

    public AreaDepen getAreaDepFk() {
        return areaDepFk;
    }

    public void setAreaDepFk(AreaDepen areaDepFk) {
        this.areaDepFk = areaDepFk;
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
        if (!(object instanceof Tema)) {
            return false;
        }
        Tema other = (Tema) object;
        if ((this.id == null && other.id != null) || (this.id != null && !this.id.equals(other.id))) {
            return false;
        }
        return true;
    }

    @Override
    public String toString() {
        return "co.mil.ejercito.getde.mesa.entidades.Tema[ id=" + id + " ]";
    }

    @Transient
    public String getEstado() {
        return (this.activo) ? "Sí" : "No";
    }

    public String getDescripcion() {
        return descripcion;
    }

    public void setDescripcion(String descripcion) {
        this.descripcion = descripcion;
    }

    public List<TemaSoporte> getTemaSoporteList() {
        return temaSoporteList;
    }

    public void setTemaSoporteList(List<TemaSoporte> temaSoporteList) {
        this.temaSoporteList = temaSoporteList;
    }

    public boolean getActivo() {
        return activo;
    }

    public void setActivo(boolean activo) {
        this.activo = activo;
    }

    public List<SubTema> getSubTemaList() {
        return SubTemaList;
    }

    public void setSubTemaList(List<SubTema> SubTemaList) {
        this.SubTemaList = SubTemaList;
    }

}
