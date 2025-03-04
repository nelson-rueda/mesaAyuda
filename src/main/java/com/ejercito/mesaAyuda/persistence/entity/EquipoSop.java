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
@Table(name = "EQUIPO_SOP")

public class EquipoSop implements Serializable {

    @Basic(optional = false)
    @Column(name = "ACTIVO")
    private int activo;

    private static final long serialVersionUID = 1L;
    // @Max(value=?)  @Min(value=?)//if you know range of your decimal fields consider using these annotations to enforce field validation
    @Id
    @Basic(optional = false)
    @GeneratedValue(generator = "SEC_EQUIPO_SOP", strategy = GenerationType.SEQUENCE)
    @SequenceGenerator(name = "SEC_EQUIPO_SOP", sequenceName = "SEC_EQUIPO_SOP", allocationSize = 1)
    @Column(name = "ID")
    private Integer id;
    @Column(name = "NOMBRE_EQUIPO")
    private String nombreEquipo;
    @Column(name = "DESCRIPCION_EQUIPO")
    private String descripcionEquipo;
    @Column(name = "IP_CREA_EQUIPO")
    private String ipCreaEquipo;
    @Column(name = "IP_ACTUALIZA_EQUIPO")
    private String ipActualizaEquipo;
    @Column(name = "QUIEN_CREA")
    private String quienCrea;
    @Column(name = "QUIEN_ACTUALIZA")
    private String quienActualiza;
    @Column(name = "FECHA_CREA")
    @Temporal(TemporalType.TIMESTAMP)
    private Date fechaCrea;
    @Column(name = "FECHA_ACTUALIZA")
    @Temporal(TemporalType.TIMESTAMP)
    private Date fechaActualiza;
    
    @OneToMany(mappedBy = "equipoSopFk")
    private List<TemaSoporte> temaSoporteList;
    
    @JoinColumn(name = "AREA_DEPEN_X_UNIDAD_FK", referencedColumnName = "ID")
    @ManyToOne(optional = false)
    private AreaDepenXUnidad areaDepenXunidadFk;
    @JoinColumn(name = "LIDER_EQ_EMPLEADO_FK", referencedColumnName = "ID")
    @ManyToOne
    private Empleado liderEqEmpleadoFk;
    @OneToMany(cascade = CascadeType.ALL, mappedBy = "equipoSopFk")
    private List<EmpXEquipo> empXEquipoList;

    public EquipoSop() {
    }

    public EquipoSop(Integer id) {
        this.id = id;
    }

    public EquipoSop(Integer id, Integer activo) {
        this.id = id;
        this.activo = activo;
    }

    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public String getNombreEquipo() {
        return nombreEquipo;
    }

    public void setNombreEquipo(String nombreEquipo) {
        this.nombreEquipo = nombreEquipo;
    }

    public String getDescripcionEquipo() {
        return descripcionEquipo;
    }

    public void setDescripcionEquipo(String descripcionEquipo) {
        this.descripcionEquipo = descripcionEquipo;
    }

    public String getIpCreaEquipo() {
        return ipCreaEquipo;
    }

    public void setIpCreaEquipo(String ipCreaEquipo) {
        this.ipCreaEquipo = ipCreaEquipo;
    }

    public String getIpActualizaEquipo() {
        return ipActualizaEquipo;
    }

    public void setIpActualizaEquipo(String ipActualizaEquipo) {
        this.ipActualizaEquipo = ipActualizaEquipo;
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

    public Empleado getLiderEqEmpleadoFk() {
        return liderEqEmpleadoFk;
    }

    public void setLiderEqEmpleadoFk(Empleado liderEqEmpleadoFk) {
        this.liderEqEmpleadoFk = liderEqEmpleadoFk;
    }

    @XmlTransient
    public List<EmpXEquipo> getEmpXEquipoList() {
        return empXEquipoList;
    }

    public void setEmpXEquipoList(List<EmpXEquipo> empXEquipoList) {
        this.empXEquipoList = empXEquipoList;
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
        if (!(object instanceof EquipoSop)) {
            return false;
        }
        EquipoSop other = (EquipoSop) object;
        if ((this.id == null && other.id != null) || (this.id != null && !this.id.equals(other.id))) {
            return false;
        }
        return true;
    }

    @Override
    public String toString() {
        return "co.mil.ejercito.getde.mesa.entidades.EquipoSop[ id=" + id + " ]";
    }

    public AreaDepenXUnidad getAreaDepenXunidadFk() {
        return areaDepenXunidadFk;
    }

    public void setAreaDepenXunidadFk(AreaDepenXUnidad areaDepenXunidadFk) {
        this.areaDepenXunidadFk = areaDepenXunidadFk;
    }


    @XmlTransient
    public List<TemaSoporte> getTemaSoporteList() {
        return temaSoporteList;
    }

    public void setTemaSoporteList(List<TemaSoporte> temaSoporteList) {
        this.temaSoporteList = temaSoporteList;
    }

    public int getActivo() {
        return activo;
    }

    public void setActivo(int activo) {
        this.activo = activo;
    }

    

}
