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
 * @author Fray.Arciniegas
 */
@Entity
@Table(name = "AREA_DEPEN")

public class AreaDepen implements Serializable {

    
    private static final long serialVersionUID = 1L;
    // @Max(value=?)  @Min(value=?)//if you know range of your decimal fields consider using these annotations to enforce field validation
    @Id
    @Basic(optional = false) 
    @GeneratedValue(generator = "SEC_AREA_DEPENDENCIA", strategy = GenerationType.SEQUENCE)
    @SequenceGenerator(name = "SEC_AREA_DEPENDENCIA", sequenceName = "SEC_AREA_DEPENDENCIA", allocationSize = 1)

    @Column(name = "ID")
    private Integer id;
    @Basic(optional = false)

    @Column(name = "ACTIVO")
    private boolean activo;
    @Column(name = "NOMBRE_AREA_DEP")
    private String nombreAreaDep;
    @Column(name = "DESCRIPCION_AREA_DEP")
    private String descripcionAreaDep;
 
    @Column(name = "QUIEN_CREA")
    private String quienCrea;
 
    @Column(name = "QUIEN_ACTUALIZA")
    private String quienActualiza;

    @Column(name = "IP_ACTUALIZA")
    private String ipActualiza;

    @Column(name = "IP_CREA")
    private String ipCrea;
    @Column(name = "FECHA_CREA")
    @Temporal(TemporalType.TIMESTAMP)
    private Date fechaCrea;
    @Column(name = "FECHA_ACTUALIZA")
    @Temporal(TemporalType.TIMESTAMP)
    private Date fechaActualiza;
    
    @Column(name = "SECCION")
    private String seccion;
    
    @OneToMany(mappedBy = "areaDepenFk")
    private List<AreaDepenXUnidad> areaDepenXUnidadList;
    
    @OneToMany(cascade = CascadeType.ALL, mappedBy = "areaDepFk")
    private List<Tema> listaTemas;

    public AreaDepen() {
    }

    public AreaDepen(Integer id) {
        this.id = id;
    }

    public AreaDepen(Integer id, boolean activo) {
        this.id = id;
        this.activo = activo;
    }

   

    public String getNombreAreaDep() {
        return nombreAreaDep;
    }

    public void setNombreAreaDep(String nombreAreaDep) {
        this.nombreAreaDep = nombreAreaDep;
    }

    public String getDescripcionAreaDep() {
        return descripcionAreaDep;
    }

    public void setDescripcionAreaDep(String descripcionAreaDep) {
        this.descripcionAreaDep = descripcionAreaDep;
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

    public String getIpActualiza() {
        return ipActualiza;
    }

    public void setIpActualiza(String ipActualiza) {
        this.ipActualiza = ipActualiza;
    }

    public String getIpCrea() {
        return ipCrea;
    }

    public void setIpCrea(String ipCrea) {
        this.ipCrea = ipCrea;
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


    
     
    
    

    @Override
    public int hashCode() {
        int hash = 0;
        hash += (id != null ? id.hashCode() : 0);
        return hash;
    }

    @Override
    public boolean equals(Object object) {
        // TODO: Warning - this method won't work in the case the id fields are not set
        if (!(object instanceof AreaDepen)) {
            return false;
        }
        AreaDepen other = (AreaDepen) object;
        if ((this.id == null && other.id != null) || (this.id != null && !this.id.equals(other.id))) {
            return false;
        }
        return true;
    }

   @Override
    public String toString() {
        return "co.mil.ejercito.getde.mesa.entidades.AreaDepen[ id=" + id + " ]";
    }
    
    @Transient
    public String getDescripcionActivo() {
       return (this.activo)?"SI":"NO";
    }

    public List<Tema> getListaTemas() {
        return listaTemas;
    }

    public void setListaTemas(List<Tema> listaTemas) {
        this.listaTemas = listaTemas;
    }

    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public String getSeccion() {
        return seccion;
    }

    public void setSeccion(String seccion) {
        this.seccion = seccion;
    }


    @XmlTransient
    public List<AreaDepenXUnidad> getAreaDepenXUnidadList() {
        return areaDepenXUnidadList;
    }

    public void setAreaDepenXUnidadList(List<AreaDepenXUnidad> areaDepenXUnidadList) {
        this.areaDepenXUnidadList = areaDepenXUnidadList;
    }

    public boolean isActivo() {
        return activo;
    }

    public void setActivo(boolean activo) {
        this.activo = activo;
    }

   

    

    
    
    
}