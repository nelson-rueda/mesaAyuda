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
import javax.persistence.JoinColumns;
import javax.persistence.ManyToOne;
import javax.persistence.OneToMany;
import javax.persistence.SequenceGenerator;
import javax.persistence.Table;
import javax.persistence.Temporal;
import javax.persistence.TemporalType;
import javax.persistence.Transient;
import javax.xml.bind.annotation.XmlTransient;

/**
 *100000022176 -> BAICC
 * @author ciro.mora
 */
@Entity
@Table(name = "AREA_DEPEN_X_UNIDAD")

public class AreaDepenXUnidad implements Serializable {

    @Basic(optional = false)

    @Column(name = "ACTIVO")
    private Integer activo;
    private static final long serialVersionUID = 1L;
    // @Max(value=?)  @Min(value=?)//if you know range of your decimal fields consider using these annotations to enforce field validation
    //se crea la secuencia para que guarde un registro en orden
    @Id
    @Basic(optional = false) 
    @GeneratedValue(generator = "SEC_AREA_DEPEN_X_UNIDAD", strategy = GenerationType.SEQUENCE)
    @SequenceGenerator(name = "SEC_AREA_DEPEN_X_UNIDAD", sequenceName = "SEC_AREA_DEPEN_X_UNIDAD", allocationSize = 1)   

    @Column(name = "ID")
    private Integer id;
    @Column(name = "FECHA_CREA")
    @Temporal(TemporalType.TIMESTAMP)
    private Date fechaCrea;
    @Column(name = "FECHA_EDITA")
    @Temporal(TemporalType.TIMESTAMP)
    private Date fechaEdita;

    @Column(name = "USUARIO_CREA")
    private String usuarioCrea;
    @Column(name = "USUARIO_MODIFICA")
    private String usuarioModifica;
    
    @OneToMany(cascade = CascadeType.ALL, mappedBy = "areaDepenXunidadFk")
    private List<EquipoSop> equipoSopList;
    @OneToMany(cascade = CascadeType.ALL, mappedBy = "areadepenXUnidadFk")
    private List<TemaSoporte> temaSoporteList;
    
    @JoinColumn(name = "AREA_DEPEN_FK", referencedColumnName = "ID")
    @ManyToOne
    private AreaDepen areaDepenFk;
    @JoinColumn(name = "EMPLEADO_JEFE_FK", referencedColumnName = "ID")
    @ManyToOne
    private Empleado empleadoJefeFk;
    @JoinColumns({
        @JoinColumn(name = "UNDE_FUERZA_FK", referencedColumnName = "FUERZA")
        , @JoinColumn(name = "UNDE_CONSECUTIVO_FK", referencedColumnName = "CONSECUTIVO")})
    @ManyToOne
    private VmwUnidadesSth vmwUnidadesSth;

    
    
    public AreaDepenXUnidad() {
    }

    public AreaDepenXUnidad (Integer id) {
        this.id = id;
    }

    public AreaDepenXUnidad(Integer id, Integer activo) {
        this.id = id;
        this.activo = activo;
    }

    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public Date getFechaCrea() {
        return fechaCrea;
    }

    public void setFechaCrea(Date fechaCrea) {
        this.fechaCrea = fechaCrea;
    }

    public Date getFechaEdita() {
        return fechaEdita;
    }

    public void setFechaEdita(Date fechaEdita) {
        this.fechaEdita = fechaEdita;
    }

    public String getUsuarioCrea() {
        return usuarioCrea;
    }

    public void setUsuarioCrea(String usuarioCrea) {
        this.usuarioCrea = usuarioCrea;
    }

    public String getUsuarioModifica() {
        return usuarioModifica;
    }

    public void setUsuarioModifica(String usuarioModifica) {
        this.usuarioModifica = usuarioModifica;
    }


    public AreaDepen getAreaDepenFk() {
        return areaDepenFk;
    }

    public void setAreaDepenFk(AreaDepen areaDepenFk) {
        this.areaDepenFk = areaDepenFk;
    }

    public Empleado getEmpleadoJefeFk() {
        return empleadoJefeFk;
    }

    public void setEmpleadoJefeFk(Empleado empleadoJefeFk) {
        this.empleadoJefeFk = empleadoJefeFk;
    }

    public VmwUnidadesSth getVmwUnidadesSth() {
        return vmwUnidadesSth;
    }

    public void setVmwUnidadesSth(VmwUnidadesSth vmwUnidadesSth) {
        this.vmwUnidadesSth = vmwUnidadesSth;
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
        if (!(object instanceof AreaDepenXUnidad)) {
            return false;
        }
        AreaDepenXUnidad other = (AreaDepenXUnidad) object;
        if ((this.id == null && other.id != null) || (this.id != null && !this.id.equals(other.id))) {
            return false;
        }
        return true;
    }

    @Override
    public String toString() {
        return "co.mil.ejercito.getde.mesa.entidades.AreaDepenXUnidad[ id=" + id + " ]";
    }
    
    @Transient
    public String getDescripcionEstado(){
    return (this.activo == 1)?"Si":"No";
    }


    @XmlTransient
    public List<EquipoSop> getEquipoSopList() {
        return equipoSopList;
    }

    public void setEquipoSopList(List<EquipoSop> equipoSopList) {
        this.equipoSopList = equipoSopList;
    }

    @XmlTransient
    public List<TemaSoporte> getTemaSoporteList() {
        return temaSoporteList;
    }

    public void setTemaSoporteList(List<TemaSoporte> temaSoporteList) {
        this.temaSoporteList = temaSoporteList;
    }

    public Integer getActivo() {
        return activo;
    }

    public void setActivo(Integer activo) {
        this.activo = activo;
    }

    

   
    
    
    
}
